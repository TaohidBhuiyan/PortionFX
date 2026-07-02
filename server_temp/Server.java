import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.*;

public class Server {

    private ServerSocket serverSocket;
    private final int PORT = 44444;
    public Connection conn;
    private final List<ClientHandler> clients = Collections.synchronizedList(new ArrayList<>());
    private final Map<Integer, List<ClientHandler>> donationMap = Collections.synchronizedMap(new HashMap<>());

    public Server() {
        connectDatabase();

        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("✅ Server started on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("🔗 New client connected: " + clientSocket.getInetAddress());

                ClientHandler handler = new ClientHandler(clientSocket, this);
                clients.add(handler);
                new Thread(handler).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void connectDatabase() {
        try {
            // Explicitly load the MySQL JDBC driver (helps when auto-loading is not active)
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException ignored) {
                // If not found, DriverManager may still auto-load via service loader
            }
            String url = "jdbc:mysql://localhost:3306/portiondb";
            String user = "root";
            String pass = "";
            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Database connected!");
        } catch (SQLException e) {
            System.err.println("❌ Database connection failed: " + e.getMessage());
            System.err.println("💡 Make sure MySQL is running and portiondb database exists");
        }
    }

    public List<ClientHandler> getClients() {
        return clients;
    }

    public void assignDonation(int donationId, ClientHandler client) {
        donationMap.putIfAbsent(donationId, new ArrayList<>());
        if (!donationMap.get(donationId).contains(client)) {
            donationMap.get(donationId).add(client);
        }
    }

    public void broadcastChat(int donationId, String message, ClientHandler sender) {
        saveChatToDB(donationId, sender.getClientName(), sender.getRole(), message);

        List<ClientHandler> receivers = donationMap.get(donationId);
        if (receivers != null) {
            for (ClientHandler client : receivers) {
                if (client != sender) {
                    client.sendMessage("[CHAT] " + sender.getClientName() + " (" + sender.getRole() + "): " + message);
                }
            }
        }
    }

    public void sendNotification(String target, String message, ClientHandler sender) {
        saveNotificationToDB(target, sender.getClientName(), message);

        boolean sent = false;
        if (target.equalsIgnoreCase("ALL")) {
            for (ClientHandler c : clients) {
                if (c != sender) c.sendMessage("[NOTIFICATION] " + message);
            }
            sent = true;
        } else {
            try {
                int donationId = Integer.parseInt(target);
                List<ClientHandler> receivers = donationMap.get(donationId);
                if (receivers != null) {
                    for (ClientHandler c : receivers) {
                        if (c != sender) {
                            c.sendMessage("[NOTIFICATION] " + message);
                            sent = true;
                        }
                    }
                }
            } catch (NumberFormatException e) {
                sender.sendMessage("⚠ Invalid donationId for NOTIFY.");
                return;
            }
        }

        if (!sent) {
            sender.sendMessage("⚠ No active clients for target: " + target);
        }
    }

    private void saveChatToDB(int donationId, String senderName, String role, String message) {
        try {
            String sql = "INSERT INTO chats (donation_id, sender_name, role, message, timestamp, is_read) VALUES (?, ?, ?, ?, NOW(), false)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, donationId);
            ps.setString(2, senderName);
            ps.setString(3, role);
            ps.setString(4, message);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void saveNotificationToDB(String target, String senderName, String message) {
        try {
            String sql = "INSERT INTO notifications (target, sender_name, message) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, target);
            ps.setString(2, senderName);
            ps.setString(3, message);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println("❌ Client disconnected: " + client.getClientName());

        for (List<ClientHandler> list : donationMap.values()) {
            list.remove(client);
        }
    }

    public void removeFromDonation(int donationId, ClientHandler client) {
        List<ClientHandler> clients = donationMap.get(donationId);
        if (clients != null) {
            clients.remove(client);
            System.out.println("❌ Client " + client.getClientName() + " left donation #" + donationId);
        }
    }

    public static void main(String[] args) {
        System.out.println("🚀 Starting PortionFX Chat Server...");
        System.out.println("📡 Server will listen on port 44444");
        System.out.println("💾 Connecting to MySQL database...");
        System.out.println();
        
        new Server();
    }
}
