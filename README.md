# PortionFX

A JavaFX-based food and clothes donation platform that connects **donors** and **volunteers** in real time — built to reduce waste and make community giving easier to coordinate.

## Overview

PortionFX lets donors post food or clothes donation requests, which volunteers can browse and accept. Once a volunteer accepts a request, a live chat opens between the donor and volunteer to coordinate pickup/delivery. Admins oversee the platform through a dedicated dashboard with notifications, reports, and settings management.

## Features

- **Donor Dashboard** — create food/clothes donation requests, track donation history
- **Volunteer Dashboard** — browse available requests, accept donations, view history of past pickups
- **Admin Dashboard** — manage users, send notifications, view reports, configure settings
- **Real-time Chat** — socket-based messaging between donor and volunteer after a donation is accepted, with persistent chat history
- **Notification System** — in-app notifications for donors, volunteers, and admins
- **Leaderboard** — recognizes top donors/volunteers
- **Authentication** — login, account creation, and forgot-password flow

## Tech Stack

- **Language:** Java
- **UI:** JavaFX (FXML) + ControlsFX + BootstrapFX + TilesFX
- **Database:** MySQL
- **Networking:** Custom Java socket server/client for real-time chat
- **Build Tool:** Maven
- **Mail:** JavaMail (javax.mail)

## Project Structure

```
src/main/java/com/portion/
├── Portion.java              # Application entry point
├── controllers/              # JavaFX FXML controllers (dashboards, chat, notifications, etc.)
├── models/                   # Data models (User, Donor, Volunteer, Admin, ChatMessage, etc.)
├── services/                 # DB connection, notifications, leaderboard logic
└── network/                  # Socket server/client for real-time chat (Server, Client, ClientHandler)

src/main/resources/
├── *.fxml                    # UI layouts for each screen
└── *.sql                     # Database setup scripts
```

## Prerequisites

- JDK 17+
- Maven
- MySQL (e.g. via XAMPP) running on `localhost:3306`

## Database Setup

1. Start MySQL (e.g. via XAMPP).
2. Create a database named `portiondb`.
3. Run the SQL setup scripts found in `src/main/resources/` (e.g. `create_chat_table.sql`, `create_settings_table.sql`, `create_volunteer_rejections_table.sql`, `enhanced_notifications.sql`, `update_database_schema.sql`) against `portiondb`.

Default connection settings (see `DBConnection.java`):
- URL: `jdbc:mysql://localhost:3306/portiondb`
- User: `root`
- Password: *(blank)*

Update these in `src/main/java/com/portion/services/DBConnection.java` if your local MySQL setup differs.

## Running the App

```bash
mvn clean javafx:run
```

The app starts at the welcome/login screen (`welcome_page.fxml`). For the chat feature, the socket server (`network/Server.java`) needs to be running separately.

## Notes

- This project was developed and tested with JavaFX 17.0.6.
- See `CHAT_SYSTEM_README.md` for chat system implementation details.
- 
