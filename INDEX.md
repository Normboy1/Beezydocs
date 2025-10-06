# 📚 Google Docs Clone - Complete Index

## 📖 Documentation Files

| File | Description | When to Read |
|------|-------------|--------------|
| **README.md** | Main documentation with full feature list and setup | Start here |
| **QUICK_START.md** | Get running in 5 minutes | Want to try it fast |
| **SETUP.md** | Detailed installation and troubleshooting | Having setup issues |
| **FEATURES.md** | Complete feature documentation | Want to know what it can do |
| **ARCHITECTURE.md** | Technical architecture and design | Understanding the codebase |
| **PROJECT_SUMMARY.md** | High-level project overview | Quick project understanding |
| **INDEX.md** | This file - navigation guide | Finding specific files |

## 🗂️ Complete File Structure

### 📁 Root Directory
```
windsurf-project-2/
├── README.md                    # Main documentation
├── QUICK_START.md              # 5-minute setup guide
├── SETUP.md                    # Detailed setup instructions
├── FEATURES.md                 # Feature documentation
├── ARCHITECTURE.md             # Technical architecture
├── PROJECT_SUMMARY.md          # Project overview
├── INDEX.md                    # This file
├── .gitignore                  # Git ignore rules
├── start-backend.sh            # Backend startup (Mac/Linux)
├── start-frontend.sh           # Frontend startup (Mac/Linux)
├── start-all.sh                # Start everything (Mac/Linux)
├── start-backend.bat           # Backend startup (Windows)
├── start-frontend.bat          # Frontend startup (Windows)
├── backend/                    # Spring Boot backend
└── frontend/                   # React frontend
```

### 📁 Backend Structure (`backend/`)

#### Configuration & Main
```
backend/
├── pom.xml                                    # Maven dependencies
├── src/main/
│   ├── java/com/docclone/
│   │   ├── GoogleDocsCloneApplication.java   # Main Spring Boot class
│   │   │
│   │   ├── config/
│   │   │   └── WebSocketConfig.java          # WebSocket configuration
│   │   │
│   │   ├── controller/
│   │   │   ├── AuthController.java           # Auth endpoints
│   │   │   ├── DocumentController.java       # Document CRUD endpoints
│   │   │   └── WebSocketController.java      # WebSocket message handler
│   │   │
│   │   ├── dto/
│   │   │   ├── AuthResponse.java             # Login/register response
│   │   │   ├── LoginRequest.java             # Login request body
│   │   │   ├── RegisterRequest.java          # Register request body
│   │   │   ├── DocumentRequest.java          # Document create/update
│   │   │   ├── DocumentResponse.java         # Document response
│   │   │   └── DocumentUpdateMessage.java    # WebSocket message
│   │   │
│   │   ├── model/
│   │   │   ├── User.java                     # User entity
│   │   │   ├── Document.java                 # Document entity
│   │   │   └── DocumentVersion.java          # Version history entity
│   │   │
│   │   ├── repository/
│   │   │   ├── UserRepository.java           # User data access
│   │   │   ├── DocumentRepository.java       # Document data access
│   │   │   └── DocumentVersionRepository.java # Version data access
│   │   │
│   │   ├── security/
│   │   │   ├── JwtUtil.java                  # JWT token utilities
│   │   │   ├── JwtRequestFilter.java         # JWT authentication filter
│   │   │   └── SecurityConfig.java           # Spring Security config
│   │   │
│   │   └── service/
│   │       ├── AuthService.java              # Authentication logic
│   │       ├── DocumentService.java          # Document business logic
│   │       └── CustomUserDetailsService.java # User details for auth
│   │
│   └── resources/
│       └── application.properties             # Application configuration
```

#### Key Backend Files

**Main Application**
- `GoogleDocsCloneApplication.java` - Spring Boot entry point

**Controllers (REST API)**
- `AuthController.java` - `/api/auth/*` endpoints
- `DocumentController.java` - `/api/documents/*` endpoints
- `WebSocketController.java` - WebSocket message handling

**Models (Database Entities)**
- `User.java` - User accounts
- `Document.java` - Documents with content
- `DocumentVersion.java` - Version history

**Security**
- `JwtUtil.java` - Token generation/validation
- `JwtRequestFilter.java` - Request authentication
- `SecurityConfig.java` - Security rules

**Services (Business Logic)**
- `AuthService.java` - Login/register logic
- `DocumentService.java` - Document operations
- `CustomUserDetailsService.java` - User loading

### 📁 Frontend Structure (`frontend/`)

```
frontend/
├── package.json                    # npm dependencies
├── public/
│   └── index.html                 # HTML template
│
└── src/
    ├── index.js                   # React entry point
    ├── index.css                  # Global styles
    ├── App.js                     # Main app component
    ├── App.css                    # App styles
    │
    ├── components/
    │   ├── Login.js               # Login page
    │   ├── Register.js            # Registration page
    │   ├── Dashboard.js           # Document list
    │   ├── Editor.js              # Document editor
    │   ├── Auth.css               # Auth page styles
    │   ├── Dashboard.css          # Dashboard styles
    │   └── Editor.css             # Editor styles
    │
    ├── context/
    │   └── AuthContext.js         # Authentication state
    │
    └── services/
        ├── documentService.js     # Document API calls
        └── websocketService.js    # WebSocket connection
```

#### Key Frontend Files

**Main Files**
- `index.js` - React entry point
- `App.js` - Main component with routing

**Components**
- `Login.js` - User login form
- `Register.js` - User registration form
- `Dashboard.js` - Document list view
- `Editor.js` - Rich text editor with collaboration

**Context**
- `AuthContext.js` - Global authentication state

**Services**
- `documentService.js` - HTTP API calls
- `websocketService.js` - WebSocket management

## 🎯 Quick Navigation

### Want to...

**Start the application?**
→ Read `QUICK_START.md`
→ Run `./start-all.sh` (Mac/Linux) or `start-backend.bat` + `start-frontend.bat` (Windows)

**Understand the features?**
→ Read `FEATURES.md`
→ Check `PROJECT_SUMMARY.md`

**Learn the architecture?**
→ Read `ARCHITECTURE.md`
→ Review backend models in `backend/src/main/java/com/docclone/model/`

**Modify the backend?**
→ Controllers: `backend/src/main/java/com/docclone/controller/`
→ Services: `backend/src/main/java/com/docclone/service/`
→ Models: `backend/src/main/java/com/docclone/model/`

**Modify the frontend?**
→ Components: `frontend/src/components/`
→ Services: `frontend/src/services/`
→ Styles: `frontend/src/components/*.css`

**Add new API endpoint?**
1. Create method in Controller (`backend/src/main/java/com/docclone/controller/`)
2. Add business logic in Service (`backend/src/main/java/com/docclone/service/`)
3. Update frontend service (`frontend/src/services/documentService.js`)

**Add new React component?**
1. Create component in `frontend/src/components/`
2. Add route in `App.js` if needed
3. Create CSS file for styling

**Change database?**
→ Edit `backend/src/main/resources/application.properties`
→ Update `pom.xml` with new database driver

**Deploy to production?**
→ Read deployment section in `ARCHITECTURE.md`
→ Update CORS origins in `SecurityConfig.java`
→ Update API URLs in frontend services

## 📊 File Count Summary

```
Backend Java Files:     20+
Frontend JS Files:      14+
CSS Files:              5
Configuration Files:    3
Documentation Files:    7
Shell Scripts:          5
Total Files:            50+
```

## 🔍 Search Guide

### Find by Feature

**Authentication**
- Backend: `backend/src/main/java/com/docclone/security/`
- Frontend: `frontend/src/context/AuthContext.js`
- Components: `Login.js`, `Register.js`

**Document Management**
- Backend: `DocumentController.java`, `DocumentService.java`
- Frontend: `Dashboard.js`, `documentService.js`

**Real-time Collaboration**
- Backend: `WebSocketController.java`, `WebSocketConfig.java`
- Frontend: `Editor.js`, `websocketService.js`

**Rich Text Editing**
- Frontend: `Editor.js` (uses Quill.js)
- Styles: `Editor.css`

**Database Models**
- Location: `backend/src/main/java/com/docclone/model/`
- Files: `User.java`, `Document.java`, `DocumentVersion.java`

### Find by Technology

**Spring Boot**
- Main: `GoogleDocsCloneApplication.java`
- Config: `application.properties`
- Dependencies: `pom.xml`

**React**
- Main: `App.js`, `index.js`
- Components: `frontend/src/components/`
- Dependencies: `package.json`

**WebSocket**
- Backend: `WebSocketConfig.java`, `WebSocketController.java`
- Frontend: `websocketService.js`

**Security**
- JWT: `JwtUtil.java`, `JwtRequestFilter.java`
- Config: `SecurityConfig.java`
- Context: `AuthContext.js`

**Database**
- Entities: `backend/src/main/java/com/docclone/model/`
- Repositories: `backend/src/main/java/com/docclone/repository/`
- Config: `application.properties`

## 🛠️ Common Tasks

### Adding a New Feature

1. **Backend**
   - Add model if needed: `model/`
   - Create repository: `repository/`
   - Add service logic: `service/`
   - Create controller endpoint: `controller/`
   - Add DTO if needed: `dto/`

2. **Frontend**
   - Create component: `components/`
   - Add service method: `services/`
   - Update routing if needed: `App.js`
   - Add styles: `*.css`

### Debugging

**Backend Issues**
- Check logs in terminal running backend
- Access H2 console: http://localhost:8080/h2-console
- Review `application.properties`

**Frontend Issues**
- Check browser console (F12)
- Review Network tab for API calls
- Check React DevTools

**WebSocket Issues**
- Check browser console for connection errors
- Verify backend WebSocket config
- Test with multiple browser windows

## 📞 Getting Help

1. **Setup Issues** → Read `SETUP.md`
2. **Feature Questions** → Read `FEATURES.md`
3. **Architecture Questions** → Read `ARCHITECTURE.md`
4. **Quick Start** → Read `QUICK_START.md`
5. **General Info** → Read `README.md`

## 🎓 Learning Path

### Beginner
1. Read `README.md`
2. Follow `QUICK_START.md`
3. Explore the UI
4. Read `FEATURES.md`

### Intermediate
1. Read `ARCHITECTURE.md`
2. Review backend controllers
3. Study frontend components
4. Understand WebSocket flow

### Advanced
1. Study security implementation
2. Review database design
3. Understand real-time collaboration
4. Plan production deployment

## ✅ Checklist for New Developers

- [ ] Read README.md
- [ ] Run QUICK_START.md
- [ ] Test all features
- [ ] Review ARCHITECTURE.md
- [ ] Explore backend code
- [ ] Explore frontend code
- [ ] Test real-time collaboration
- [ ] Check H2 database console
- [ ] Read API documentation
- [ ] Understand security flow

## 🎉 You're All Set!

This index should help you navigate the entire project. Start with the documentation that matches your needs, and refer back here whenever you need to find a specific file or feature.

**Happy Coding! 🚀**
