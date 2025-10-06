# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Prerequisites Check
```bash
java -version    # Need Java 17+
node -v          # Need Node.js 16+
mvn -v           # Need Maven 3.6+
```

### Option 1: Automatic Start (Recommended for Mac/Linux)

```bash
# Make scripts executable (first time only)
chmod +x *.sh

# Start everything at once
./start-all.sh
```

### Option 2: Manual Start

**Terminal 1 - Backend:**
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd frontend
npm install
npm start
```

### Option 3: Windows

**Command Prompt 1:**
```cmd
start-backend.bat
```

**Command Prompt 2:**
```cmd
start-frontend.bat
```

## 📍 Access Points

- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080
- **H2 Console**: http://localhost:8080/h2-console

## 🎯 First Steps

1. **Register** - Create your account at http://localhost:3000/register
2. **Login** - Sign in with your credentials
3. **Create Document** - Click "New Document" button
4. **Start Typing** - Your work auto-saves every 2 seconds!

## 🧪 Test Real-time Collaboration

1. Open two browser windows (or use incognito mode)
2. Register/login with two different accounts
3. Create a document with Account 1
4. Toggle "Public" checkbox in the editor
5. Open the same document with Account 2
6. Type in one window - see it appear in the other! ✨

## 📚 Key Features to Try

- ✍️ **Rich Text Editing** - Bold, italic, headers, lists, colors
- 💾 **Auto-save** - No save button needed
- 👥 **Collaboration** - Multiple users editing together
- 🔒 **Public/Private** - Control document visibility
- 📱 **Responsive** - Works on mobile and desktop

## 🛠️ Troubleshooting

### Backend won't start
```bash
# Check if port 8080 is in use
lsof -i :8080

# Kill the process if needed
kill -9 <PID>
```

### Frontend won't start
```bash
# Clear and reinstall
rm -rf node_modules package-lock.json
npm install
```

### Can't login
- Ensure backend is running (check http://localhost:8080)
- Check browser console for errors
- Try registering a new account

## 📖 Documentation

- **README.md** - Full documentation
- **SETUP.md** - Detailed setup instructions
- **FEATURES.md** - Complete feature list
- **ARCHITECTURE.md** - Technical architecture

## 🎓 Example Workflow

```bash
# 1. Start the application
./start-all.sh

# 2. Open browser to http://localhost:3000

# 3. Register account
Username: john_doe
Email: john@example.com
Password: password123

# 4. Create document
Title: "My First Document"

# 5. Start editing with rich text features!
```

## 💡 Pro Tips

- **Auto-save**: Just type - it saves automatically
- **Formatting**: Use the toolbar for rich text features
- **Collaboration**: Add users via "Add Collaborator" (coming soon)
- **Public Docs**: Toggle the "Public" checkbox to share with everyone
- **Navigation**: Click "Back" to return to dashboard

## 🔥 Common Commands

```bash
# Backend
cd backend
mvn clean install          # Build project
mvn spring-boot:run        # Start server
mvn test                   # Run tests

# Frontend
cd frontend
npm install                # Install dependencies
npm start                  # Start dev server
npm run build              # Production build

# Both
./start-all.sh            # Start everything (Mac/Linux)
```

## 🎉 You're Ready!

Your Google Docs clone is now running. Start creating and collaborating!

Need help? Check the full README.md or open an issue.
