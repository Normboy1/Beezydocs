#!/bin/bash

echo "🚀 Starting Google Docs Clone Frontend..."
echo ""

cd frontend

# Check if Node.js is installed
if ! command -v node &> /dev/null
then
    echo "❌ Node.js is not installed. Please install Node.js first."
    exit 1
fi

# Check if npm is installed
if ! command -v npm &> /dev/null
then
    echo "❌ npm is not installed. Please install npm first."
    exit 1
fi

# Check if node_modules exists
if [ ! -d "node_modules" ]; then
    echo "📦 Installing dependencies..."
    npm install
    
    if [ $? -ne 0 ]; then
        echo ""
        echo "❌ Failed to install dependencies."
        exit 1
    fi
fi

echo ""
echo "✅ Dependencies ready!"
echo ""
echo "🎯 Starting React development server..."
echo "Frontend will be available at: http://localhost:3000"
echo ""

npm start
