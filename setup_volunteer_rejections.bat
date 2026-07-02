@echo off
echo ========================================
echo Setting up Volunteer Rejections Table
echo ========================================
echo.

echo Please run the following SQL commands in your MySQL client:
echo.
echo CREATE TABLE IF NOT EXISTS volunteer_rejections (
echo     id INT AUTO_INCREMENT PRIMARY KEY,
echo     donation_id INT NOT NULL,
echo     volunteer_email VARCHAR(255) NOT NULL,
echo     rejected_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
echo     FOREIGN KEY (donation_id) REFERENCES donations(donation_id) ON DELETE CASCADE,
echo     UNIQUE KEY unique_rejection (donation_id, volunteer_email)
echo );
echo.
echo CREATE INDEX IF NOT EXISTS idx_volunteer_rejections_donation ON volunteer_rejections(donation_id);
echo CREATE INDEX IF NOT EXISTS idx_volunteer_rejections_volunteer ON volunteer_rejections(volunteer_email);
echo.
echo ========================================
echo.
echo This table will track which volunteers have rejected which requests,
echo so rejected requests won't appear again for the same volunteer.
echo.
pause
