@echo off
echo ========================================
echo Creating Settings Table for PortionFX
echo ========================================
echo.

echo Please run the following SQL commands in your MySQL client:
echo.
echo CREATE TABLE IF NOT EXISTS settings (
echo     id INT AUTO_INCREMENT PRIMARY KEY,
echo     setting_key VARCHAR(100) NOT NULL UNIQUE,
echo     setting_value TEXT,
echo     description TEXT,
echo     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
echo     updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
echo );
echo.
echo INSERT INTO settings (setting_key, setting_value, description) VALUES
echo ('theme', 'Light', 'Application theme (Light/Dark/Custom)'),
echo ('language', 'English', 'Application language (English/Bangla)'),
echo ('monthly_goal', '100', 'Monthly donation target'),
echo ('analytics_timeframe', 'Monthly', 'Analytics display timeframe (Weekly/Monthly/Yearly)'),
echo ('leaderboard_update_frequency', 'Daily', 'Leaderboard update frequency (Real-time/Hourly/Daily)')
echo ON DUPLICATE KEY UPDATE setting_value = VALUES(setting_value);
echo.
echo ========================================
echo.
echo Alternatively, the settings table will be created automatically
echo when you first try to save UI settings in the Admin Settings Panel.
echo.
pause
