@echo off
echo Starting Google Docs Clone Frontend...
echo.

cd frontend

if not exist "node_modules\" (
    echo Installing dependencies...
    call npm install
    
    if %ERRORLEVEL% NEQ 0 (
        echo.
        echo Failed to install dependencies.
        pause
        exit /b 1
    )
)

echo.
echo Dependencies ready!
echo.
echo Starting React development server...
echo Frontend will be available at: http://localhost:3000
echo.

call npm start
