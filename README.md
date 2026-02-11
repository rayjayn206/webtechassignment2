# REST API Comprehensive Guide

Complete Spring Boot REST API implementation covering 5 main questions + bonus UserProfile API.

## Project Structure

```
myapp/
├── src/main/java/com/myproject/myapp/
│   ├── model/
│   │   ├── Book.java
│   │   ├── Student.java
│   │   ├── MenuItem.java
│   │   ├── Product.java
│   │   ├── Task.java
│   │   ├── UserProfile.java
│   │   └── ApiResponse.java
│   ├── controller/
│   │   ├── BookController.java
│   │   ├── StudentController.java
│   │   ├── MenuController.java
│   │   ├── ProductController.java
│   │   ├── TaskController.java
│   │   └── UserProfileController.java
│   └── MyappApplication.java
├── pom.xml
└── mvnw/mvnw.cmd
```

## How to Run

```bash
cd c:\Users\jj\Downloads\myapp\myapp
mvnw clean spring-boot:run
```

Server will start on `http://localhost:8080`

---

## Question 1: Library Book Management API (20 Points)

### Endpoints

#### GET /api/books
Get all books
```bash
curl http://localhost:8080/api/books
```

**Response:**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008
  },
  {
    "id": 2,
    "title": "Effective Java",
    "author": "Joshua Bloch",
    "isbn": "978-0134685991",
    "publicationYear": 2018
  },
  {
    "id": 3,
    "title": "Design Patterns",
    "author": "Gang of Four",
    "isbn": "978-0201633610",
    "publicationYear": 1994
  }
]
```

#### GET /api/books/{id}
Get specific book by ID
```bash
curl http://localhost:8080/api/books/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert Martin",
  "isbn": "978-0132350884",
  "publicationYear": 2008
}
```

#### GET /api/books/search?title={title}
Search books by title
```bash
curl http://localhost:8080/api/books/search?title=Clean
```

**Response:**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008
  }
]
```

#### POST /api/books
Add new book
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "The Pragmatic Programmer",
    "author": "David Thomas",
    "isbn": "978-0201616224",
    "publicationYear": 1999
  }'
```

**Response (201 Created):**
```json
{
  "id": 4,
  "title": "The Pragmatic Programmer",
  "author": "David Thomas",
  "isbn": "978-0201616224",
  "publicationYear": 1999
}
```

#### DELETE /api/books/{id}
Delete book by ID
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

**Response (204 No Content)**

---

## Question 2: Student Registration API (20 Points)

### Sample Data (5 students)
- John Doe (Computer Science, GPA: 3.8)
- Jane Smith (Computer Science, GPA: 3.9)
- Bob Johnson (Mathematics, GPA: 3.6)
- Alice Williams (Computer Science, GPA: 3.5)
- Charlie Brown (Physics, GPA: 3.2)

### Endpoints

#### GET /api/students
Get all students
```bash
curl http://localhost:8080/api/students
```

**Response:**
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "major": "Computer Science",
    "gpa": 3.8
  },
  {
    "studentId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane@example.com",
    "major": "Computer Science",
    "gpa": 3.9
  }
]
```

#### GET /api/students/{studentId}
Get student by ID
```bash
curl http://localhost:8080/api/students/1
```

#### GET /api/students/major/{major}
Get students by major
```bash
curl http://localhost:8080/api/students/major/Computer%20Science
```

**Response:**
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "major": "Computer Science",
    "gpa": 3.8
  },
  {
    "studentId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane@example.com",
    "major": "Computer Science",
    "gpa": 3.9
  },
  {
    "studentId": 4,
    "firstName": "Alice",
    "lastName": "Williams",
    "email": "alice@example.com",
    "major": "Computer Science",
    "gpa": 3.5
  }
]
```

#### GET /api/students/filter?gpa={minGpa}
Filter students by minimum GPA
```bash
curl http://localhost:8080/api/students/filter?gpa=3.5
```

**Response (3 students with GPA >= 3.5):**
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "major": "Computer Science",
    "gpa": 3.8
  },
  {
    "studentId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane@example.com",
    "major": "Computer Science",
    "gpa": 3.9
  },
  {
    "studentId": 3,
    "firstName": "Bob",
    "lastName": "Johnson",
    "email": "bob@example.com",
    "major": "Mathematics",
    "gpa": 3.6
  },
  {
    "studentId": 4,
    "firstName": "Alice",
    "lastName": "Williams",
    "email": "alice@example.com",
    "major": "Computer Science",
    "gpa": 3.5
  }
]
```

#### POST /api/students
Register new student
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "David",
    "lastName": "Miller",
    "email": "david@example.com",
    "major": "Engineering",
    "gpa": 3.7
  }'
```

**Response (201 Created):**
```json
{
  "studentId": 6,
  "firstName": "David",
  "lastName": "Miller",
  "email": "david@example.com",
  "major": "Engineering",
  "gpa": 3.7
}
```

#### PUT /api/students/{studentId}
Update student information
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jonathan",
    "lastName": "Doe",
    "email": "jonathan@example.com",
    "major": "Computer Science",
    "gpa": 3.9
  }'
```

**Response (200 OK):**
```json
{
  "studentId": 1,
  "firstName": "Jonathan",
  "lastName": "Doe",
  "email": "jonathan@example.com",
  "major": "Computer Science",
  "gpa": 3.9
}
```

---

## Question 3: Restaurant Menu API (20 Points)

### Sample Menu Items (8 items)
1. Spring Rolls (Appetizer, $5.99)
2. Caesar Salad (Appetizer, $8.99)
3. Grilled Salmon (Main Course, $18.99)
4. Ribeye Steak (Main Course, $24.99)
5. Pasta Carbonara (Main Course, $14.99 - unavailable)
6. Chocolate Cake (Dessert, $7.99)
7. Cheesecake (Dessert, $8.99)
8. Iced Tea (Beverage, $2.99)

### Endpoints

#### GET /api/menu
Get all menu items
```bash
curl http://localhost:8080/api/menu
```

#### GET /api/menu/{id}
Get specific menu item
```bash
curl http://localhost:8080/api/menu/1
```

**Response:**
```json
{
  "id": 1,
  "name": "Spring Rolls",
  "description": "Vietnamese appetizer with shrimp",
  "price": 5.99,
  "category": "Appetizer",
  "available": true
}
```

#### GET /api/menu/category/{category}
Get items by category
```bash
curl http://localhost:8080/api/menu/category/Appetizer
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "Spring Rolls",
    "description": "Vietnamese appetizer with shrimp",
    "price": 5.99,
    "category": "Appetizer",
    "available": true
  },
  {
    "id": 2,
    "name": "Caesar Salad",
    "description": "Fresh romaine lettuce salad",
    "price": 8.99,
    "category": "Appetizer",
    "available": true
  }
]
```

#### GET /api/menu/available?available=true
Get only available items
```bash
curl http://localhost:8080/api/menu/available?available=true
```

#### GET /api/menu/search?name={name}
Search menu items by name
```bash
curl http://localhost:8080/api/menu/search?name=Steak
```

**Response:**
```json
[
  {
    "id": 4,
    "name": "Ribeye Steak",
    "description": "Premium cut steak",
    "price": 24.99,
    "category": "Main Course",
    "available": true
  }
]
```

#### POST /api/menu
Add new menu item
```bash
curl -X POST http://localhost:8080/api/menu \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Bruschetta",
    "description": "Toasted bread with tomato",
    "price": 6.99,
    "category": "Appetizer",
    "available": true
  }'
```

**Response (201 Created):**
```json
{
  "id": 9,
  "name": "Bruschetta",
  "description": "Toasted bread with tomato",
  "price": 6.99,
  "category": "Appetizer",
  "available": true
}
```

#### PUT /api/menu/{id}/availability
Toggle item availability
```bash
curl -X PUT http://localhost:8080/api/menu/5/availability
```

**Response:**
```json
{
  "id": 5,
  "name": "Pasta Carbonara",
  "description": "Italian pasta with bacon and cream",
  "price": 14.99,
  "category": "Main Course",
  "available": true
}
```

#### DELETE /api/menu/{id}
Delete menu item
```bash
curl -X DELETE http://localhost:8080/api/menu/1
```

**Response (204 No Content)**

---

## Question 4: E-Commerce Product API (25 Points)

### Sample Products (10 items)
1. Laptop (Electronics, Dell, $999.99, stock: 5)
2. Mouse (Electronics, Logitech, $29.99, stock: 20)
3. Keyboard (Electronics, Corsair, $89.99, stock: 15)
4. Monitor (Electronics, Samsung, $399.99, stock: 8)
5. Headphones (Electronics, Sony, $199.99, stock: 12)
6. Coffee Maker (Home & Kitchen, Philips, $79.99, stock: 10)
7. Blender (Home & Kitchen, Ninja, $49.99, stock: 0)
8. Toaster (Home & Kitchen, Breville, $39.99, stock: 7)
9. Running Shoes (Sports, Nike, $119.99, stock: 25)
10. Yoga Mat (Sports, Adidas, $24.99, stock: 18)

### Endpoints

#### GET /api/products
Get all products (with pagination)
```bash
curl http://localhost:8080/api/products
curl http://localhost:8080/api/products?page=1&limit=5
```

#### GET /api/products/{productId}
Get product details
```bash
curl http://localhost:8080/api/products/1
```

**Response:**
```json
{
  "productId": 1,
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "category": "Electronics",
  "stockQuantity": 5,
  "brand": "Dell"
}
```

#### GET /api/products/category/{category}
Get products by category
```bash
curl http://localhost:8080/api/products/category/Electronics
```

#### GET /api/products/brand/{brand}
Get products by brand
```bash
curl http://localhost:8080/api/products/brand/Sony
```

#### GET /api/products/search?keyword={keyword}
Search products by name or description
```bash
curl http://localhost:8080/api/products/search?keyword=wireless
```

#### GET /api/products/price-range?min={min}&max={max}
Get products within price range
```bash
curl http://localhost:8080/api/products/price-range?min=50&max=200
```

**Response:**
```json
[
  {
    "productId": 2,
    "name": "Mouse",
    "description": "Wireless mouse",
    "price": 29.99,
    "category": "Electronics",
    "stockQuantity": 20,
    "brand": "Logitech"
  },
  {
    "productId": 3,
    "name": "Keyboard",
    "description": "Mechanical keyboard",
    "price": 89.99,
    "category": "Electronics",
    "stockQuantity": 15,
    "brand": "Corsair"
  },
  {
    "productId": 5,
    "name": "Headphones",
    "description": "Noise-cancelling headphones",
    "price": 199.99,
    "category": "Electronics",
    "stockQuantity": 12,
    "brand": "Sony"
  },
  {
    "productId": 6,
    "name": "Coffee Maker",
    "description": "Automatic coffee maker",
    "price": 79.99,
    "category": "Home & Kitchen",
    "stockQuantity": 10,
    "brand": "Philips"
  }
]
```

#### GET /api/products/in-stock
Get products with stock > 0
```bash
curl http://localhost:8080/api/products/in-stock
```

#### POST /api/products
Add new product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Mechanical Watch",
    "description": "Swiss automatic watch",
    "price": 249.99,
    "category": "Accessories",
    "stockQuantity": 8,
    "brand": "Rolex"
  }'
```

**Response (201 Created):**
```json
{
  "productId": 11,
  "name": "Mechanical Watch",
  "description": "Swiss automatic watch",
  "price": 249.99,
  "category": "Accessories",
  "stockQuantity": 8,
  "brand": "Rolex"
}
```

#### PUT /api/products/{productId}
Update product details
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Laptop",
    "description": "High-performance gaming laptop",
    "price": 1299.99,
    "category": "Electronics",
    "stockQuantity": 3,
    "brand": "Dell"
  }'
```

#### PATCH /api/products/{productId}/stock?quantity={quantity}
Update stock quantity
```bash
curl -X PATCH http://localhost:8080/api/products/1/stock?quantity=10
```

**Response:**
```json
{
  "productId": 1,
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "category": "Electronics",
  "stockQuantity": 10,
  "brand": "Dell"
}
```

#### DELETE /api/products/{productId}
Delete product
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

**Response (204 No Content)**

---

## Question 5: Task Management API (15 Points)

### Sample Tasks
1. Complete project (HIGH, 2026-02-15)
2. Review code (MEDIUM, 2026-02-10)
3. Fix bugs (HIGH, 2026-02-05) - completed
4. Write documentation (LOW, 2026-02-20)
5. Test endpoints (MEDIUM, 2026-02-12)

### Endpoints

#### GET /api/tasks
Get all tasks
```bash
curl http://localhost:8080/api/tasks
```

**Response:**
```json
[
  {
    "taskId": 1,
    "title": "Complete project",
    "description": "Finish the REST API project",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  },
  {
    "taskId": 2,
    "title": "Review code",
    "description": "Code review for the team",
    "completed": false,
    "priority": "MEDIUM",
    "dueDate": "2026-02-10"
  }
]
```

#### GET /api/tasks/{taskId}
Get task by ID
```bash
curl http://localhost:8080/api/tasks/1
```

#### GET /api/tasks/status?completed={true/false}
Get tasks by completion status
```bash
curl http://localhost:8080/api/tasks/status?completed=false
curl http://localhost:8080/api/tasks/status?completed=true
```

#### GET /api/tasks/priority/{priority}
Get tasks by priority
```bash
curl http://localhost:8080/api/tasks/priority/HIGH
```

**Response:**
```json
[
  {
    "taskId": 1,
    "title": "Complete project",
    "description": "Finish the REST API project",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  },
  {
    "taskId": 3,
    "title": "Fix bugs",
    "description": "Fix reported bugs in the system",
    "completed": true,
    "priority": "HIGH",
    "dueDate": "2026-02-05"
  }
]
```

#### POST /api/tasks
Create new task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Deploy to production",
    "description": "Deploy API to production server",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-25"
  }'
```

**Response (201 Created):**
```json
{
  "taskId": 6,
  "title": "Deploy to production",
  "description": "Deploy API to production server",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-25"
}
```

#### PUT /api/tasks/{taskId}
Update task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete project",
    "description": "Finish and test the REST API project",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-20"
  }'
```

#### PATCH /api/tasks/{taskId}/complete
Mark task as completed
```bash
curl -X PATCH http://localhost:8080/api/tasks/1/complete
```

**Response:**
```json
{
  "taskId": 1,
  "title": "Complete project",
  "description": "Finish the REST API project",
  "completed": true,
  "priority": "HIGH",
  "dueDate": "2026-02-15"
}
```

#### DELETE /api/tasks/{taskId}
Delete task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

**Response (204 No Content)**

---

## Bonus: User Profile API (20 Points)

### Sample Users
1. john_doe (USA, age 28, active)
2. jane_smith (Canada, age 32, active)
3. bob_wilson (USA, age 25, inactive)
4. alice_johnson (UK, age 30, active)

### Endpoints

#### GET /api/users
Get all users
```bash
curl http://localhost:8080/api/users
```

**Response:**
```json
{
  "success": true,
  "message": "Users retrieved successfully",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software engineer",
      "active": true
    },
    {
      "userId": 2,
      "username": "jane_smith",
      "email": "jane@example.com",
      "fullName": "Jane Smith",
      "age": 32,
      "country": "Canada",
      "bio": "Product manager",
      "active": true
    }
  ]
}
```

#### GET /api/users/{userId}
Get user by ID
```bash
curl http://localhost:8080/api/users/1
```

**Response:**
```json
{
  "success": true,
  "message": "User retrieved successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software engineer",
    "active": true
  }
}
```

#### GET /api/users/search/username/{username}
Search by username
```bash
curl http://localhost:8080/api/users/search/username/john_doe
```

#### GET /api/users/country/{country}
Get users by country
```bash
curl http://localhost:8080/api/users/country/USA
```

#### GET /api/users/age-range?minAge={minAge}&maxAge={maxAge}
Filter by age range
```bash
curl http://localhost:8080/api/users/age-range?minAge=25&maxAge=32
```

#### POST /api/users
Create user profile
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "charlie_brown",
    "email": "charlie@example.com",
    "fullName": "Charlie Brown",
    "age": 29,
    "country": "USA",
    "bio": "Data scientist"
  }'
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 5,
    "username": "charlie_brown",
    "email": "charlie@example.com",
    "fullName": "Charlie Brown",
    "age": 29,
    "country": "USA",
    "bio": "Data scientist",
    "active": true
  }
}
```

#### PUT /api/users/{userId}
Update user profile
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "email": "john.doe@example.com",
    "fullName": "John Doe",
    "age": 29,
    "country": "USA",
    "bio": "Senior Software Engineer"
  }'
```

#### PATCH /api/users/{userId}/activate
Activate user
```bash
curl -X PATCH http://localhost:8080/api/users/3/activate
```

#### PATCH /api/users/{userId}/deactivate
Deactivate user
```bash
curl -X PATCH http://localhost:8080/api/users/3/deactivate
```

#### DELETE /api/users/{userId}
Delete user
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

---

## HTTP Status Codes

- **200 OK** - Successful GET, PUT request
- **201 Created** - Successful POST request
- **204 No Content** - Successful DELETE request
- **404 Not Found** - Resource not found
- **400 Bad Request** - Invalid request

## Testing with Postman

1. Import the endpoints above into Postman
2. Create requests for each endpoint
3. Test with sample data
4. Verify status codes and responses

## Code Quality Features

✅ Meaningful variable names  
✅ Proper Java naming conventions  
✅ RESTful HTTP methods (GET, POST, PUT, DELETE, PATCH)  
✅ Appropriate HTTP status codes  
✅ Generic response wrapper (ApiResponse)  
✅ Sample data for testing  
✅ Comments in code  
✅ Consistent indentation and formatting
