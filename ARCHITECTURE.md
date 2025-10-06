# Architecture Documentation

## System Overview

Google Docs Clone is a full-stack web application that enables real-time collaborative document editing. The system follows a client-server architecture with RESTful APIs and WebSocket connections for real-time features.

## High-Level Architecture

```
┌─────────────────────────────────────────────────────────┐
│                     Frontend (React)                     │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │  Components  │  │   Context    │  │   Services   │  │
│  │  - Login     │  │  - Auth      │  │  - Document  │  │
│  │  - Dashboard │  │              │  │  - WebSocket │  │
│  │  - Editor    │  │              │  │  - Axios     │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────┘
                          │
                          │ HTTP/WebSocket
                          ▼
┌─────────────────────────────────────────────────────────┐
│                  Backend (Spring Boot)                   │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │ Controllers  │  │   Services   │  │ Repositories │  │
│  │  - Auth      │  │  - Auth      │  │  - User      │  │
│  │  - Document  │  │  - Document  │  │  - Document  │  │
│  │  - WebSocket │  │  - UserDtls  │  │  - Version   │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
│                                                          │
│  ┌──────────────┐  ┌──────────────┐                    │
│  │   Security   │  │    Config    │                    │
│  │  - JWT       │  │  - WebSocket │                    │
│  │  - Filter    │  │  - Security  │                    │
│  └──────────────┘  └──────────────┘                    │
└─────────────────────────────────────────────────────────┘
                          │
                          ▼
                  ┌───────────────┐
                  │  H2 Database  │
                  │  - users      │
                  │  - documents  │
                  │  - versions   │
                  └───────────────┘
```

## Backend Architecture

### Layer Structure

#### 1. Controller Layer
**Responsibility**: Handle HTTP requests and WebSocket messages

- **AuthController**: User registration and login
- **DocumentController**: CRUD operations for documents
- **WebSocketController**: Real-time document updates

**Key Patterns**:
- RESTful endpoint design
- Request/Response DTOs
- Exception handling
- CORS configuration

#### 2. Service Layer
**Responsibility**: Business logic and transaction management

- **AuthService**: User authentication and JWT generation
- **DocumentService**: Document operations and permissions
- **CustomUserDetailsService**: Spring Security integration

**Key Patterns**:
- Transaction boundaries
- Business rule enforcement
- Permission checks
- Version management

#### 3. Repository Layer
**Responsibility**: Data access and persistence

- **UserRepository**: User CRUD operations
- **DocumentRepository**: Document queries with custom methods
- **DocumentVersionRepository**: Version history tracking

**Key Patterns**:
- Spring Data JPA
- Custom query methods
- Relationship management

#### 4. Security Layer
**Responsibility**: Authentication and authorization

- **JwtUtil**: Token generation and validation
- **JwtRequestFilter**: Request interception and authentication
- **SecurityConfig**: Security rules and CORS

**Key Patterns**:
- JWT-based authentication
- Stateless sessions
- BCrypt password hashing
- Filter chain configuration

### Data Models

#### Entity Relationships

```
User (1) ──owns──> (*) Document
User (*) ──collaborates──> (*) Document
Document (1) ──has──> (*) DocumentVersion
User (1) ──creates──> (*) DocumentVersion
```

#### User Entity
```java
- id: Long (PK)
- username: String (unique)
- email: String (unique)
- password: String (hashed)
- createdAt: LocalDateTime
- documents: Set<Document> (mapped)
```

#### Document Entity
```java
- id: Long (PK)
- title: String
- content: Text
- owner: User (FK)
- collaborators: Set<User> (many-to-many)
- createdAt: LocalDateTime
- updatedAt: LocalDateTime
- isPublic: boolean
```

#### DocumentVersion Entity
```java
- id: Long (PK)
- document: Document (FK)
- content: Text
- user: User (FK)
- versionNumber: Integer
- createdAt: LocalDateTime
```

### API Design

#### REST Endpoints

**Authentication**
- `POST /api/auth/register` - Create new user
- `POST /api/auth/login` - Authenticate user

**Documents**
- `GET /api/documents` - List user's documents
- `GET /api/documents/{id}` - Get document details
- `POST /api/documents` - Create new document
- `PUT /api/documents/{id}` - Update document
- `DELETE /api/documents/{id}` - Delete document
- `POST /api/documents/{id}/collaborators` - Add collaborator

#### WebSocket Protocol

**Connection**
- Endpoint: `/ws`
- Protocol: STOMP over SockJS
- Fallback: Long polling

**Topics**
- `/topic/document/{documentId}` - Document updates

**Message Format**
```json
{
  "documentId": 123,
  "content": "document content",
  "username": "user1",
  "action": "update|join|leave",
  "cursorPosition": 42
}
```

## Frontend Architecture

### Component Hierarchy

```
App
├── AuthProvider (Context)
│   ├── Login
│   ├── Register
│   ├── Dashboard
│   │   └── DocumentCard (multiple)
│   └── Editor
│       └── ReactQuill
```

### State Management

#### Global State (Context)
- **AuthContext**: User authentication state
  - user: Current user object
  - login(): Authentication function
  - register(): Registration function
  - logout(): Sign out function

#### Local State (Component)
- Document list (Dashboard)
- Document content (Editor)
- Form inputs (Login, Register)
- UI state (modals, loading)

### Service Layer

#### documentService.js
- HTTP requests for document operations
- Axios instance with auth headers
- Error handling

#### websocketService.js
- WebSocket connection management
- STOMP client wrapper
- Message sending/receiving
- Connection lifecycle

#### AuthContext.js
- Authentication state management
- Token storage
- Axios configuration
- User session handling

### Routing

```
/ → redirect to /dashboard
/login → Login component
/register → Register component
/dashboard → Dashboard (protected)
/document/:id → Editor (protected)
```

**Route Protection**: PrivateRoute wrapper checks authentication

## Communication Flow

### Authentication Flow

```
1. User submits credentials
   ↓
2. Frontend sends POST /api/auth/login
   ↓
3. Backend validates credentials
   ↓
4. Backend generates JWT token
   ↓
5. Frontend stores token in localStorage
   ↓
6. Frontend sets Authorization header
   ↓
7. User redirected to dashboard
```

### Document Loading Flow

```
1. User clicks document
   ↓
2. Frontend navigates to /document/:id
   ↓
3. Frontend sends GET /api/documents/:id
   ↓
4. Backend checks permissions
   ↓
5. Backend returns document data
   ↓
6. Frontend renders editor
   ↓
7. Frontend connects WebSocket
   ↓
8. User can start editing
```

### Real-time Update Flow

```
1. User types in editor
   ↓
2. Frontend debounces input (2s)
   ↓
3. Frontend sends WebSocket message
   ↓
4. Backend broadcasts to topic
   ↓
5. All subscribers receive update
   ↓
6. Frontend updates editor content
   ↓
7. Backend saves to database
```

## Security Architecture

### Authentication
- JWT tokens with HS256 signing
- Token expiration (24 hours default)
- Refresh on page load
- Logout clears token

### Authorization
- Owner-based permissions
- Collaborator access control
- Public document visibility
- Protected API endpoints

### Data Protection
- BCrypt password hashing (strength 10)
- HTTPS recommended for production
- CORS restrictions
- SQL injection prevention (JPA)

### WebSocket Security
- Token validation on connect
- Topic-based access control
- Message validation
- Rate limiting (recommended)

## Database Design

### Schema

```sql
-- Users table
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(255) UNIQUE NOT NULL,
  email VARCHAR(255) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  created_at TIMESTAMP
);

-- Documents table
CREATE TABLE documents (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  content TEXT,
  owner_id BIGINT NOT NULL,
  created_at TIMESTAMP,
  updated_at TIMESTAMP,
  is_public BOOLEAN DEFAULT FALSE,
  FOREIGN KEY (owner_id) REFERENCES users(id)
);

-- Document collaborators (join table)
CREATE TABLE document_collaborators (
  document_id BIGINT,
  user_id BIGINT,
  PRIMARY KEY (document_id, user_id),
  FOREIGN KEY (document_id) REFERENCES documents(id),
  FOREIGN KEY (user_id) REFERENCES users(id)
);

-- Document versions
CREATE TABLE document_versions (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  document_id BIGINT NOT NULL,
  content TEXT,
  user_id BIGINT,
  version_number INT,
  created_at TIMESTAMP,
  FOREIGN KEY (document_id) REFERENCES documents(id),
  FOREIGN KEY (user_id) REFERENCES users(id)
);
```

### Indexes
- Primary keys on all tables
- Unique indexes on username, email
- Foreign key indexes
- Composite index on document_collaborators

## Scalability Considerations

### Current Limitations
- In-memory database (single instance)
- No caching layer
- Single server deployment
- No load balancing

### Scaling Strategies

#### Horizontal Scaling
- Multiple backend instances
- Load balancer (Nginx, AWS ALB)
- Session stickiness for WebSocket
- Shared database

#### Database Scaling
- PostgreSQL for production
- Read replicas
- Connection pooling
- Query optimization

#### Caching
- Redis for session storage
- Document content caching
- User data caching
- Cache invalidation strategy

#### WebSocket Scaling
- Redis pub/sub for message broker
- Sticky sessions
- WebSocket gateway
- Message queue (RabbitMQ, Kafka)

## Deployment Architecture

### Development
```
localhost:3000 (React Dev Server)
    ↓
localhost:8080 (Spring Boot)
    ↓
H2 In-Memory Database
```

### Production (Recommended)
```
CDN (Static Assets)
    ↓
Load Balancer
    ↓
Multiple Backend Instances
    ↓
PostgreSQL Database (Primary + Replicas)
    ↓
Redis Cache
```

## Performance Optimization

### Frontend
- Code splitting
- Lazy loading
- Debounced auto-save
- Optimistic UI updates
- Service worker (future)

### Backend
- Connection pooling
- Query optimization
- Lazy loading
- Transaction management
- Caching strategy

### Network
- Gzip compression
- CDN for static assets
- WebSocket compression
- HTTP/2 support

## Monitoring & Logging

### Backend Logging
- Spring Boot Actuator
- Log levels (DEBUG, INFO, ERROR)
- Request/response logging
- Exception tracking

### Frontend Logging
- Console logging
- Error boundaries
- Analytics (future)
- Performance monitoring

### Metrics
- Response times
- Error rates
- Active connections
- Database queries
- WebSocket messages

## Testing Strategy

### Backend Tests
- Unit tests (JUnit)
- Integration tests
- Repository tests
- Controller tests
- Security tests

### Frontend Tests
- Component tests (React Testing Library)
- Integration tests
- E2E tests (Cypress/Playwright)
- Snapshot tests

### Manual Testing
- Cross-browser testing
- Mobile responsiveness
- Real-time collaboration
- Performance testing

## Technology Stack Summary

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: H2 (dev), PostgreSQL (prod)
- **Security**: Spring Security + JWT
- **WebSocket**: STOMP over SockJS
- **ORM**: Hibernate/JPA
- **Build Tool**: Maven

### Frontend
- **Framework**: React 18
- **Language**: JavaScript (ES6+)
- **Routing**: React Router 6
- **HTTP Client**: Axios
- **WebSocket**: SockJS + STOMP
- **Editor**: Quill.js
- **Build Tool**: Create React App

### DevOps
- **Version Control**: Git
- **CI/CD**: GitHub Actions (future)
- **Containerization**: Docker (future)
- **Hosting**: AWS/Heroku (future)

## Design Patterns Used

### Backend
- **MVC Pattern**: Controller-Service-Repository
- **Dependency Injection**: Spring IoC
- **Repository Pattern**: Spring Data JPA
- **DTO Pattern**: Request/Response objects
- **Filter Pattern**: JWT authentication
- **Observer Pattern**: WebSocket messaging

### Frontend
- **Component Pattern**: React components
- **Context Pattern**: Global state
- **Service Pattern**: API abstraction
- **HOC Pattern**: PrivateRoute wrapper
- **Custom Hooks**: useAuth

## Best Practices Implemented

### Code Quality
- Separation of concerns
- Single responsibility principle
- DRY (Don't Repeat Yourself)
- Meaningful naming
- Code documentation

### Security
- Input validation
- Output encoding
- Authentication required
- Authorization checks
- Secure password storage

### Performance
- Lazy loading
- Debouncing
- Connection pooling
- Query optimization
- Efficient rendering

### Maintainability
- Modular structure
- Clear architecture
- Documentation
- Error handling
- Logging
