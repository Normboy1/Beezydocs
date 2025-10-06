# Quick Setup Guide

## Step 1: Install Prerequisites

### Java
```bash
# Check if Java 17+ is installed
java -version

# If not installed, download from:
# https://www.oracle.com/java/technologies/downloads/
```

### Node.js
```bash
# Check if Node.js is installed
node -v
npm -v

# If not installed, download from:
# https://nodejs.org/
```

### Maven
```bash
# Check if Maven is installed
mvn -v

# If not installed, download from:
# https://maven.apache.org/download.cgi
```

## Step 2: Start Backend

Open a terminal and run:

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Wait for the message: "Started GoogleDocsCloneApplication"

Backend will be available at: http://localhost:8080

## Step 3: Start Frontend

Open a NEW terminal and run:

```bash
cd frontend
npm install
npm start
```

Frontend will automatically open at: http://localhost:3000

## Step 4: Create Your First Document

1. Register a new account
2. Login with your credentials
3. Click "New Document"
4. Start typing!

## Testing Real-time Collaboration

1. Open the app in two different browsers (or incognito mode)
2. Login with different accounts
3. Create a document with one account
4. Make it public or add the other user as collaborator
5. Open the same document in both browsers
6. Type in one browser and see changes appear in the other!

## Common Issues

### Backend won't start
- Check if port 8080 is available
- Verify Java 17+ is installed
- Run `mvn clean install` again

### Frontend won't start
- Delete `node_modules` folder
- Run `npm install` again
- Check if port 3000 is available

### Can't login
- Make sure backend is running
- Check browser console for errors
- Verify credentials are correct

## Next Steps

- Explore the rich text editor features
- Try creating multiple documents
- Test real-time collaboration with a friend
- Check out the H2 database console at http://localhost:8080/h2-console

## Need Help?

Check the main README.md for detailed documentation and troubleshooting.
