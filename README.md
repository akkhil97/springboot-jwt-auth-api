This project is a JWT Authentication REST API developed using Spring Boot.
It demonstrates secure user authentication and authorization using JSON Web Tokens (JWT).

The application provides endpoints for user registration, login, and logout, 
while protecting APIs using Spring Security filters. Logout is implemented 
by blacklisting tokens to prevent reuse until expiration.

Key Features:
- User Registration & Login
- JWT Token Generation & Validation
- Spring Security Integration
- Token Blacklisting for Secure Logout
- RESTful API Architecture
- Clean layered structure (Controller → Service → Repository)

This project was built to understand real-world authentication flows, 
security configuration, and stateless session handling in backend systems.
