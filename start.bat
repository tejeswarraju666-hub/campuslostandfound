@echo off
echo Starting Campus Lost and Found Application...
echo Port: 9090
echo Database: MySQL (localhost:3306/campus_lost_found)
echo.
cd /d "C:\CampusLostAndFound"
"apache-maven-3.9.6\bin\mvn.cmd" spring-boot:run
pause