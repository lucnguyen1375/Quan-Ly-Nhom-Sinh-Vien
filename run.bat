@echo off
echo ========================================
echo HE THONG QUAN LY NHOM SINH VIEN
echo ========================================
echo.
echo Dang compile du an...
call mvn clean compile
echo.
echo Dang khoi chay ung dung...
call mvn exec:java -Dexec.mainClass="org.example.Main"
pause

