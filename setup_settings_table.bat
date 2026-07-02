@echo off
echo Setting up Settings Table...
echo.

REM Read the SQL file and execute it
echo Creating settings table and inserting default values...

REM You can manually run this SQL in your MySQL client:
echo.
echo Please run the following SQL commands in your MySQL client:
echo.
type src\main\resources\create_settings_table.sql
echo.
echo.
echo Or copy the SQL file content and execute it in your MySQL client.
echo.
pause
