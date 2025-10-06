@echo off
echo Starting Google Docs Clone Backend...
echo.

cd backend

echo Building the project...
call mvn clean install -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Build successful!
    echo.
    echo Starting Spring Boot application...
    echo Backend will be available at: http://localhost:8080
    echo.
    call mvn spring-boot:run
) else (
    echo.
    echo Build failed. Please check the errors above.
    pause
    exit /b 1
)
