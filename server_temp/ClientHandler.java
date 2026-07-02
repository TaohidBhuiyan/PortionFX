import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;
    private Server server;
    private String clientName;
    private String role;

    public ClientHandler(Socket socket, Server server) {
        this.clientSocket = socket;
        this.server = server;
    }

    @Override
    public void run() {
        try {
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("📨 Received: " + inputLine);
                handleMessage(inputLine);
            }
        } catch (IOException e) {
            System.out.println("❌ Error handling client: " + e.getMessage());
        } finally {
            try {
                in.close();
                out.close();
                clientSocket.close();
                server.removeClient(this);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void handleMessage(String message) {
        if (message.contains(":")) {
            String[] parts = message.split(":", 2);
            if (parts.length == 2) {
                String command = parts[0];
                String data = parts[1];
                
                if (command.equals("Donor") || command.equals("Volunteer") || command.equals("Admin")) {
                    this.role = command;
                    this.clientName = data;
                    System.out.println("👤 Client registered: " + role + " - " + clientName);
                    return;
                }
            }
        }

        if (message.startsWith("JOIN_CHAT:")) {
            int donationId = Integer.parseInt(message.substring(10));
            server.assignDonation(donationId, this);
            System.out.println("💬 " + clientName + " joined chat for donation #" + donationId);
        } else if (message.startsWith("LEAVE_CHAT:")) {
            int donationId = Integer.parseInt(message.substring(11));
            server.removeFromDonation(donationId, this);
            System.out.println("👋 " + clientName + " left chat for donation #" + donationId);
        } else if (message.startsWith("CHAT:")) {
            String[] parts = message.split(":", 3);
            if (parts.length == 3) {
                int donationId = Integer.parseInt(parts[1]);
                String chatMessage = parts[2];
                server.broadcastChat(donationId, chatMessage, this);
            }
        } else if (message.startsWith("NOTIFY:")) {
            String[] parts = message.split(":", 3);
            if (parts.length == 3) {
                String target = parts[1];
                String notification = parts[2];
                server.sendNotification(target, notification, this);
            }
        }
    }

    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        }
    }

    public String getClientName() {
        return clientName;
    }

    public String getRole() {
        return role;
    }
}
