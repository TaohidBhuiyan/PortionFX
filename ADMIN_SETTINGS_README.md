# Admin Settings Panel - Feature Documentation

## Overview
The Admin Settings Panel provides comprehensive administrative controls for the PortionFX application, allowing administrators to manage database operations, UI preferences, donation settings, and system analytics.

## Features

### 🗄️ Database & Backup Settings

#### Backup Database
- **Manual Backup**: Create database backups on-demand
- **Automatic Timestamps**: Backups include timestamp in filename
- **Complete Export**: Exports users, donations, and notifications tables
- **SQL Format**: Backups are saved as SQL files for easy restoration

#### Restore Database
- **File Selection**: Choose backup files to restore from
- **Confirmation Dialog**: Prevents accidental data loss
- **Complete Restoration**: Restores all tables and data

#### Clear Old Data
- **Automated Cleanup**: Removes donations older than 1 year
- **Notification Cleanup**: Removes notifications older than 6 months
- **Confirmation Required**: Prevents accidental data deletion

#### Data Export
- **Donor Export**: Export donor information to CSV format
- **Donation Export**: Export donation records with donor details
- **CSV Format**: Compatible with Excel and other spreadsheet applications

### 🎨 Interface & UI Settings

#### Theme Mode
- **Light Theme**: Default light color scheme
- **Dark Theme**: Dark mode for reduced eye strain
- **Custom Theme**: Future support for custom color schemes

#### Language Settings
- **English**: Default English interface
- **Bangla**: Bengali language support (future implementation)

#### Settings Persistence
- **Database Storage**: All settings saved to database
- **Real-time Updates**: Changes applied immediately
- **Cross-session Persistence**: Settings maintained between sessions

### 🎁 Donation Settings

#### Donation Category Manager
- **Add Categories**: Create new donation categories
- **Remove Categories**: Delete existing categories
- **Dynamic Loading**: Categories loaded from database
- **Validation**: Prevents empty or duplicate categories

#### Monthly Goal Setup
- **Target Setting**: Set monthly donation targets
- **Numeric Validation**: Ensures valid number input
- **Database Storage**: Goals stored for reporting

### 📊 Analytics & System Insights

#### Growth Graph Settings
- **Timeframe Options**: Weekly, Monthly, Yearly views
- **Configurable Display**: Customize analytics timeframes
- **Performance Optimization**: Adjust data loading frequency

#### Leaderboard Update Rules
- **Real-time Updates**: Instant leaderboard refresh
- **Hourly Updates**: Balance between performance and freshness
- **Daily Updates**: Reduced server load option

#### System Performance Logs
- **Server Status**: Current system health
- **Database Connection**: Connection status monitoring
- **User Statistics**: Total users and donations count
- **System Uptime**: Server availability tracking

## Technical Implementation

### Database Schema
```sql
CREATE TABLE settings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    setting_key VARCHAR(100) NOT NULL UNIQUE,
    setting_value TEXT,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### File Structure
- `admin_settings.fxml`: UI layout and styling
- `AdminSettingsController.java`: Business logic and event handling
- `create_settings_table.sql`: Database schema setup

### Key Methods

#### Database Operations
- `backupDatabase()`: Creates SQL backup files
- `restoreDatabase()`: Restores from backup files
- `clearOldData()`: Removes outdated records
- `exportToCSV()`: Exports data to CSV format

#### Settings Management
- `saveSettingsToDatabase()`: Persists configuration
- `loadCurrentSettings()`: Loads saved preferences
- `saveUISettings()`: Applies UI changes

#### Analytics
- `viewPerformanceLogs()`: Displays system metrics
- `getTotalUsers()`: Counts registered users
- `getTotalDonations()`: Counts donation records

## Usage Instructions

### Accessing Settings
1. Login as Administrator
2. Navigate to Admin Dashboard
3. Click "Settings" in the sidebar
4. Configure desired settings
5. Click appropriate save buttons

### Database Backup
1. Click "Backup Database"
2. Choose save location
3. Backup file created with timestamp
4. Store backup securely

### Data Export
1. Select export type (Donors/Donations)
2. Choose save location
3. CSV file generated
4. Open in Excel or similar application

### Category Management
1. Enter new category name
2. Click "Add" to create
3. Select existing category
4. Click "Remove" to delete

## Security Considerations

### Data Protection
- Confirmation dialogs for destructive operations
- Backup verification before restoration
- Input validation for all user inputs

### Access Control
- Admin-only access to settings panel
- Secure database connections
- Error handling for failed operations

## Future Enhancements

### Planned Features
- **Automated Backups**: Scheduled backup system
- **Advanced Analytics**: Detailed performance metrics
- **User Management**: Advanced user administration
- **System Monitoring**: Real-time system health dashboard
- **Audit Logs**: Track all administrative actions

### Integration Opportunities
- **Email Notifications**: Backup completion alerts
- **Cloud Storage**: Automatic backup to cloud services
- **API Integration**: External system connectivity
- **Mobile Support**: Mobile admin interface

## Troubleshooting

### Common Issues
1. **Backup Fails**: Check database permissions
2. **Export Errors**: Verify file write permissions
3. **Settings Not Saving**: Check database connection
4. **Performance Issues**: Review system resources

### Error Messages
- All operations include user-friendly error messages
- Detailed logging for debugging
- Graceful failure handling

## Support
For technical support or feature requests, contact the development team or refer to the main application documentation.
