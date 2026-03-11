package com.klef.fsad.exam;

import java.io.Serializable;
import java.sql.Date;

/**
 * Product Entity Class
 * Represents a product with auto-generated ID and relevant attributes
 */
public class Product implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private int id;                    // Auto-generated ID
    private String name;               // Product Name
    private String description;        // Product Description
    private Date date;                 // Product Date
    private String status;             // Product Status (Active/Inactive)
    
    // Default Constructor
    public Product() {
        super();
    }
    
    // Constructor without ID (for new records)
    public Product(String name, String description, Date date, String status) {
        super();
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
    }
    
    // Constructor with all fields (for existing records)
    public Product(int id, String name, String description, Date date, String status) {
        super();
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    // toString method for better display
    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", description=" + description 
               + ", date=" + date + ", status=" + status + "]";
    }
}
