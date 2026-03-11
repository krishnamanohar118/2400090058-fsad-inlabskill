package com.klef.fsad.exam;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * ClientDemo Class
 * Demonstrates Product CRUD operations (Create/Insert and Update)
 */
public class ClientDemo {
    
    /**
     * Insert a new product record into the database
     * @param product Product object containing product details
     * @return true if insertion successful, false otherwise
     */
    public static boolean insertProduct(Product product) {
        String insertSQL = "INSERT INTO product(name, description, date, status) VALUES(?, ?, ?, ?)";
        Connection connection = null;
        
        try {
            connection = DatabaseConnection.getConnection();
            
            try(PreparedStatement pstmt = connection.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
                
                pstmt.setString(1, product.getName());
                pstmt.setString(2, product.getDescription());
                pstmt.setDate(3, product.getDate());
                pstmt.setString(4, product.getStatus());
                
                int rowsAffected = pstmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    // Retrieve auto-generated ID
                    try(ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            product.setId(generatedKeys.getInt(1));
                            System.out.println("✓ Product inserted successfully with ID: " + product.getId());
                            System.out.println("  Details: " + product);
                            return true;
                        }
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("✗ JDBC Driver Error: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.out.println("✗ SQL Error during INSERT: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        
        return false;
    }
    
    /**
     * Update an existing product record
     * @param product Product object with updated details
     * @return true if update successful, false otherwise
     */
    public static boolean updateProduct(Product product) {
        String updateSQL = "UPDATE product SET name=?, description=?, date=?, status=? WHERE id=?";
        Connection connection = null;
        
        try {
            connection = DatabaseConnection.getConnection();
            
            try(PreparedStatement pstmt = connection.prepareStatement(updateSQL)) {
                
                pstmt.setString(1, product.getName());
                pstmt.setString(2, product.getDescription());
                pstmt.setDate(3, product.getDate());
                pstmt.setString(4, product.getStatus());
                pstmt.setInt(5, product.getId());
                
                int rowsAffected = pstmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    System.out.println("✓ Product updated successfully with ID: " + product.getId());
                    System.out.println("  Updated Details: " + product);
                    return true;
                } else {
                    System.out.println("✗ No product found with ID: " + product.getId());
                    return false;
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("✗ JDBC Driver Error: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.out.println("✗ SQL Error during UPDATE: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }
    
    /**
     * Display all products from database
     */
    public static void displayAllProducts() {
        String selectSQL = "SELECT * FROM product";
        Connection connection = null;
        
        try {
            connection = DatabaseConnection.getConnection();
            
            try(Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(selectSQL)) {
                
                System.out.println("\n========== ALL PRODUCTS ==========");
                int count = 0;
                
                while (rs.next()) {
                    count++;
                    Product product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDate("date"),
                        rs.getString("status")
                    );
                    System.out.println(count + ". " + product);
                }
                
                if (count == 0) {
                    System.out.println("No products found in database.");
                }
                System.out.println("==================================\n");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("✗ JDBC Driver Error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("✗ SQL Error during SELECT: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }
    
    /**
     * Create the product table if it doesn't exist
     */
    public static void createProductTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS product (" +
                                 "id INT PRIMARY KEY AUTO_INCREMENT, " +
                                 "name VARCHAR(100) NOT NULL, " +
                                 "description TEXT, " +
                                 "date DATE, " +
                                 "status VARCHAR(50) NOT NULL" +
                                 ")";
        Connection connection = null;
        
        try {
            connection = DatabaseConnection.getConnection();
            
            try(Statement stmt = connection.createStatement()) {
                stmt.execute(createTableSQL);
                System.out.println("✓ Product table created/verified successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("✗ JDBC Driver Error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("✗ SQL Error: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }
    
    /**
     * Main method - Demonstrates INSERT and UPDATE operations
     */
    public static void main(String[] args) {
        System.out.println("\n========== PRODUCT MANAGEMENT SYSTEM ==========");
        System.out.println("Database: fsadexam\n");
        
        // Create product table
        createProductTable();
        
        System.out.println("\n---------- OPERATION 1: INSERT PRODUCTS ----------");
        
        // Insert Product 1
        Product product1 = new Product(
            "Laptop",
            "High-performance laptop for professionals",
            Date.valueOf("2026-03-11"),
            "Active"
        );
        insertProduct(product1);
        
        System.out.println();
        
        // Insert Product 2
        Product product2 = new Product(
            "Monitor",
            "4K Ultra HD Display Monitor",
            Date.valueOf("2026-02-15"),
            "Active"
        );
        insertProduct(product2);
        
        System.out.println();
        
        // Insert Product 3
        Product product3 = new Product(
            "Keyboard",
            "Mechanical Gaming Keyboard with RGB",
            Date.valueOf("2026-01-20"),
            "Inactive"
        );
        insertProduct(product3);
        
        // Display all products
        displayAllProducts();
        
        System.out.println("---------- OPERATION 2: UPDATE PRODUCTS ----------");
        
        // Update Product 1 - Change Name and Status
        if (product1.getId() > 0) {
            product1.setName("Gaming Laptop Pro");
            product1.setStatus("Inactive");
            updateProduct(product1);
        }
        
        System.out.println();
        
        // Update Product 2 - Change Description and Status
        if (product2.getId() > 0) {
            product2.setDescription("8K Ultra HD Display Monitor with HDR");
            product2.setStatus("Active");
            updateProduct(product2);
        }
        
        System.out.println();
        
        // Update Product 3 - Change Status
        if (product3.getId() > 0) {
            product3.setStatus("Active");
            updateProduct(product3);
        }
        
        // Display all products after updates
        displayAllProducts();
        
        System.out.println("========== OPERATIONS COMPLETED SUCCESSFULLY ==========\n");
    }
}
