@echo off
echo ====================================
echo   Stock Trading Platform - CodeAlpha
echo ====================================
echo.

if not exist "data" mkdir data
echo Created data folder for storage...

echo Compiling Java files...
javac -d bin -sourcepath src/main/java src/main/java/com/stocktrader/**/*.java src/main/java/com/stocktrader/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b
)

echo Running application...
java -cp bin com.stocktrader.Main

pause