# PortionFX Chat System Implementation

## Overview
This document describes the implementation of a real-time chat system between donors and volunteers in the PortionFX application. The chat system enables communication when a volunteer accepts a donation request from a donor.

## Features
- **Real-time messaging** using socket connections
- **Chat history persistence** in database
- **User-friendly chat interface** with message bubbles
- **Automatic chat room creation** when volunteer accepts request
- **Message timestamps** and sender identification
- **Connection status indicators**

## Architecture

### Components

#### 1. ChatMessage Model (`src/main/java/com/portion/models/ChatMessage.java`)
- Represents a chat message with metadata
- Includes sender information, timestamp, and read status
- Provides helper methods for display formatting

#### 2. ChatController (`src/main/java/com/portion/controllers/ChatController.java`)
- Manages the chat UI and socket communication
- Handles message sending/receiving
- Loads chat history from database
- Provides static method to open chat windows

#### 3. Chat UI (`src/main/resources/chat.fxml`)
- Modern chat interface with message bubbles
- Real-time message display
- Input area with send button
- Connection status indicator

#### 4. Enhanced Network Components
- **Server.java**: Enhanced with chat room management and message routing
- **ClientHandler.java**: Added chat command handling (JOIN_CHAT, LEAVE_CHAT, CHAT)
- **Client.java**: Added chat-specific methods for joining/leaving chat rooms

#### 5. Database Integration
- **chats table**: Stores all chat messages with metadata
- **notifications table**: Stores system notifications
- **DatabaseSetup.java**: Utility class for creating required tables

## Database Schema

### Chats Table
```sql
CREATE TABLE chats (
    message_id INT AUTO_INCREMENT PRIMARY KEY,
    donation_id INT NOT NULL,
    sender_name VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL,
    message TEXT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_read BOOLEAN DEFAULT FALSE,
    INDEX idx_donation_id (donation_id),
    INDEX idx_timestamp (timestamp)
);
```

### Notifications Table
```sql
CREATE TABLE notifications (
    notification_id INT AUTO_INCREMENT PRIMARY KEY,
    target VARCHAR(50) NOT NULL,
    sender_name VARCHAR(100) NOT NULL,
    message TEXT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_read BOOLEAN DEFAULT FALSE,
    INDEX idx_target (target),
    INDEX idx_timestamp (timestamp)
);
```

## How It Works

### 1. Volunteer Accepts Request
1. Volunteer views donation request in `NewRequestController`
2. Clicks "Accept" button
3. System updates donation status to "Collected"
4. Chat window automatically opens with donor information

### 2. Chat Room Creation
1. Both donor and volunteer join the chat room using `JOIN_CHAT:donationId`
2. Server assigns both users to the donation's chat room
3. Messages are broadcasted to all users in the same donation room

### 3. Message Flow
1. User types message and clicks send
2. Message is sent via socket: `CHAT:donationId:message`
3. Server broadcasts to all users in the donation room
4. Message is saved to database
5. All connected users receive the message in real-time

### 4. Donor Access to Chats
1. Donor can access "Active Chats" from dashboard
2. Shows all donations with status "Collected" (accepted by volunteer)
3. Click "Chat" button to open chat window with assigned volunteer

## Socket Commands

### Client to Server
- `JOIN_CHAT:donationId` - Join chat room for specific donation
- `LEAVE_CHAT:donationId` - Leave chat room
- `CHAT:donationId:message` - Send message to chat room

### Server to Client
- `[CHAT] senderName (role): message` - Broadcasted chat message
- `[NOTIFICATION] message` - System notification
- `✅ Joined chat for donation #donationId` - Confirmation message

## Usage Instructions

### For Volunteers
1. Login to volunteer dashboard
2. Go to "New Requests"
3. Review donation request details
4. Click "Accept" to accept the request
5. Chat window will automatically open
6. Start communicating with the donor

### For Donors
1. Login to donor dashboard
2. Click "💬 Active Chats" in the sidebar
3. View all accepted donations
4. Click "💬 Chat" button for any donation
5. Chat window opens with assigned volunteer
6. Start communicating about the donation

## Setup Instructions

### 1. Database Setup
Run the database setup to create required tables:
```bash
java com.portion.DatabaseSetup
```

Or manually execute the SQL in `src/main/resources/create_chat_table.sql`

### 2. Start Server
```bash
java com.portion.network.Server
```

### 3. Start Application
Launch the PortionFX application and login as donor or volunteer.

## Technical Details

### Message Format
- **Outgoing**: `CHAT:donationId:message`
- **Incoming**: `[CHAT] senderName (role): message`

### Chat Room Management
- Each donation has its own chat room identified by `donationId`
- Users are automatically assigned to chat rooms when they join
- Messages are only broadcasted to users in the same room

### Real-time Updates
- Uses JavaFX Platform.runLater() for thread-safe UI updates
- Socket connections provide real-time message delivery
- Automatic scrolling to latest messages

### Error Handling
- Connection status indicators
- Graceful handling of disconnections
- Database error logging
- Input validation for message format

## Future Enhancements
- Message read receipts
- File/image sharing
- Message search functionality
- Chat notifications
- Message encryption
- Group chats for multiple volunteers
- Chat history export

## Troubleshooting

### Common Issues
1. **Chat window doesn't open**: Check if server is running and client is connected
2. **Messages not appearing**: Verify database connection and table creation
3. **Connection issues**: Check server port (44444) and firewall settings

### Debug Information
- Server logs show client connections and message routing
- Client logs show received messages
- Database logs show message persistence

## Security Considerations
- Messages are stored in plain text (consider encryption for production)
- No authentication for chat rooms (relies on application-level auth)
- Socket connections are not encrypted (consider SSL/TLS for production)

## Performance Notes
- Messages are stored in database for persistence
- Real-time delivery via socket connections
- Efficient message routing using donation ID mapping
- Automatic cleanup of disconnected clients
