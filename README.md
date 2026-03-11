# Product Management System - Setup & Execution Guide

## Project Structure

```
e:\full stack lab\
├── src\
│   └── com\klef\fsad\exam\
│       ├── Product.java
│       ├── DatabaseConnection.java
│       └── ClientDemo.java
├── bin\ (will be created after compilation)
├── lib\ (for external JAR files)
├── database_setup.sql
└── README.md
```

## Prerequisites

1. **Java Development Kit (JDK)**
   - JDK 8 or higher
   - Set JAVA_HOME environment variable

2. **MySQL Server**
   - MySQL 5.7 or higher
   - Ensure MySQL is running

3. **MySQL JDBC Driver**
   - mysql-connector-java-8.0.x.jar
   - Place in `lib\` directory

## Step 1: Download MySQL JDBC Driver

**Option A: Using Maven**
- If you have Maven installed, you can download it automatically

**Option B: Manual Download**
1. Download from: https://dev.mysql.com/downloads/connector/j/
2. Extract the JAR file
3. Place `mysql-connector-java-X.X.X.jar` in the `lib\` directory

## Step 2: Setup Database

1. Open MySQL Command Line or MySQL Workbench
2. Execute the SQL script:
   ```sql
   -- Copy and paste the contents of database_setup.sql
   -- Or execute directly:
   source E:\full stack lab\database_setup.sql;
   ```

3. Verify database creation:
   ```sql
   USE fsadexam;
   SHOW TABLES;
   DESC product;
   ```

## Step 3: Compile the Java Code

### Using Command Prompt:

```batch
cd e:\full stack lab

:: Create bin directory
mkdir bin

:: Compile with MySQL JDBC Driver in classpath
javac -d bin -cp "lib\mysql-connector-java-8.0.X.jar" src\com\klef\fsad\exam\*.java
```

### Or use this batch script:

Create `compile.bat` in the project root:
```batch
@echo off
cd e:\full stack lab
mkdir bin 2>nul
javac -d bin -cp "lib\mysql-connector-java-8.0.X.jar" src\com\klef\fsad\exam\*.java
if %errorlevel% equ 0 (
    echo Compilation successful!
) else (
    echo Compilation failed!
)
pause
```

## Step 4: Run the Application

### From Command Prompt:

```batch
cd e:\full stack lab\bin

:: Run with JDBC driver in classpath
java -cp ".;../lib/mysql-connector-java-8.0.X.jar" com.klef.fsad.exam.ClientDemo
```

### Or use this batch script:

Create `run.bat` in the project root:
```batch
@echo off
cd e:\full stack lab\bin
java -cp ".;../lib/mysql-connector-java-8.0.X.jar" com.klef.fsad.exam.ClientDemo
pause
```

## Expected Output

```
========== PRODUCT MANAGEMENT SYSTEM ==========
Database: fsadexam

✓ Product table created/verified successfully!
✓ Database connection established successfully!

---------- OPERATION 1: INSERT PRODUCTS ----------

✓ Product inserted successfully with ID: 1
  Details: Product [id=1, name=Laptop, description=High-performance laptop for professionals, date=2026-03-11, status=Active]

✓ Product inserted successfully with ID: 2
  Details: Product [id=2, name=Monitor, description=4K Ultra HD Display Monitor, date=2026-02-15, status=Active]

✓ Product inserted successfully with ID: 3
  Details: Product [id=3, name=Keyboard, description=Mechanical Gaming Keyboard with RGB, date=2026-01-20, status=Inactive]

========== ALL PRODUCTS ==========
1. Product [id=1, name=Laptop, description=High-performance laptop for professionals, date=2026-03-11, status=Active]
2. Product [id=2, name=Monitor, description=4K Ultra HD Display Monitor, date=2026-02-15, status=Active]
3. Product [id=3, name=Keyboard, description=Mechanical Gaming Keyboard with RGB, date=2026-01-20, status=Inactive]
==================================

---------- OPERATION 2: UPDATE PRODUCTS ----------

✓ Product updated successfully with ID: 1
  Updated Details: Product [id=1, name=Gaming Laptop Pro, description=High-performance laptop for professionals, date=2026-03-11, status=Inactive]

✓ Product updated successfully with ID: 2
  Updated Details: Product [id=2, name=Monitor, description=8K Ultra HD Display Monitor with HDR, date=2026-02-15, status=Active]

✓ Product updated successfully with ID: 3
  Updated Details: Product [id=3, name=Keyboard, description=Mechanical Gaming Keyboard with RGB, date=2026-01-20, status=Active]

========== ALL PRODUCTS ==========
1. Product [id=1, name=Gaming Laptop Pro, description=High-performance laptop for professionals, date=2026-03-11, status=Inactive]
2. Product [id=2, name=Monitor, description=8K Ultra HD Display Monitor with HDR, date=2026-02-15, status=Active]
3. Product [id=3, name=Keyboard, description=Mechanical Gaming Keyboard with RGB, date=2026-01-20, status=Active]
==================================

========== OPERATIONS COMPLETED SUCCESSFULLY ==========
```

## Project Classes

### 1. **Product.java**
- **Purpose**: Entity class representing a product
- **Attributes**: id, name, description, date, status
- **Features**:
  - Auto-generated ID
  - Multiple constructors
  - Getter/Setter methods
  - toString() method

### 2. **DatabaseConnection.java**
- **Purpose**: Utility class for database operations
- **Features**:
  - Connection management
  - Error handling
  - Connection pooling support

### 3. **ClientDemo.java**
- **Purpose**: Main application class demonstrating CRUD operations
- **Features**:
  - **insertProduct()**: Insert new product records
  - **updateProduct()**: Update existing product records
  - **displayAllProducts()**: Display all products
  - **createProductTable()**: Initialize database table

## Key Features

✓ **Auto-generated ID**: ID is automatically generated using AUTO_INCREMENT
✓ **Insert Operation**: Add new products to database
✓ **Update Operation**: Modify existing product records by ID
✓ **Error Handling**: Comprehensive exception handling
✓ **Connection Management**: Proper resource management
✓ **Input Validation**: Validates data before operations

## Troubleshooting

### Error: "Can't connect to MySQL server"
- Verify MySQL is running
- Check database credentials in DatabaseConnection.java
- Ensure database 'fsadexam' is created

### Error: "JDBC Driver not found"
- Download MySQL Connector JAR
- Place in `lib\` directory
- Update classpath with correct JAR filename

### Error: "Table 'product' doesn't exist"
- Execute the database_setup.sql script
- Or the createProductTable() method will auto-create it on first run

### Compilation Errors
- Ensure JDK is properly installed
- Check JAVA_HOME environment variable
- Verify all source files are in correct package structure

## Database Credentials

**Default Credentials (Edit in DatabaseConnection.java if different):**
- **Host**: localhost
- **Port**: 3306
- **Username**: root
- **Password**: root
- **Database**: fsadexam

## Notes

- The ID is auto-generated in MySQL and cannot be set during INSERT
- Status field accepts values like "Active" or "Inactive"
- Date field uses java.sql.Date format
- All operations include proper error handling and logging
