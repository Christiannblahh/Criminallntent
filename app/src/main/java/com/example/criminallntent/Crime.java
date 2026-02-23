package com.example.criminallntent;

import java.util.Date;
import java.util.UUID;

/**
 * Crime data model class.
 * Each crime represents a simple record with basic details.
 */
public class Crime {
    
    private UUID id;
    private String title;
    private Date date;
    private boolean isSolved;
    
    public Crime() {
        this(UUID.randomUUID());
    }
    
    public Crime(UUID id) {
        this.id = id;
        this.date = new Date();
        this.title = "";
        this.isSolved = false;
    }
    
    // Getters and Setters
    
    public UUID getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public boolean isSolved() {
        return isSolved;
    }
    
    public void setSolved(boolean solved) {
        isSolved = solved;
    }
}

