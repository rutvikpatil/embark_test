@echo off
echo ==========================================
echo      Running Embark Automation Test
echo ==========================================
call mvn clean test -Dtest=EmbarkE2ETest
echo.
echo ==========================================
echo      Test Execution Completed
echo ==========================================
pause