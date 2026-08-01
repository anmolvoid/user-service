# User Service API

Base URL: http://localhost:8081

## 1. Register User
- Method: POST
- Path: /api/users/register
- Purpose: create a new user account.
- Why created: this is the main onboarding endpoint for new customers.

Request body:
```json
{
  "name": "Alice",
  "email": "alice@example.com",
  "password": "secret123"
}
```

Response:
```json
{
  "id": 1,
  "name": "Alice",
  "email": "alice@example.com"
}
```

## 2. Get User by ID
- Method: GET
- Path: /api/users/{id}
- Purpose: retrieve a user profile by their ID.
- Why created: other services can validate or fetch user information.
