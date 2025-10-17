# Campus Lost and Found - API Endpoints

## ✅ Application Running Successfully on http://localhost:8085

### Available REST API Endpoints:

**Authentication:**
- POST http://localhost:8085/auth/register
- POST http://localhost:8085/auth/login

**Items:**
- GET http://localhost:8085/items (get all items)
- POST http://localhost:8085/items (create item)
- GET http://localhost:8085/items/location?location=Library (filter by location)
- PUT http://localhost:8085/items/{id}/claim?userId=1 (claim item)

**Users:**
- GET http://localhost:8085/users (get all users)
- GET http://localhost:8085/users/{id} (get user by ID)
- POST http://localhost:8085/users (create user)

**Categories:**
- GET http://localhost:8085/categories (get all categories)

### Test Examples:

**1. Get all items:**
```
GET http://localhost:8085/items
```

**2. Register user:**
```
POST http://localhost:8085/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "USER"
}
```

**3. Create item:**
```
POST http://localhost:8085/items
Content-Type: application/json

{
  "title": "Lost Phone",
  "description": "iPhone 13 Pro",
  "categoryId": 1,
  "status": "LOST",
  "location": "Library"
}
```

### The Whitelabel Error is NORMAL - it means your API is working!
Use the endpoints above instead of accessing the root URL.