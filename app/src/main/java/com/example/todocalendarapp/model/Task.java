package com.example.todocalendarapp.model;

import java.io.Serializable;
import java.util.Date;

public class Task implements Serializable {
    private int id;
    private String title;
    private String description;
    private Date dueDate;
    private boolean isCompleted;
    private int priority;

    // Construc hhh:DDDD
    public Task(int id, String title, String description, Date dueDate, int priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.isCompleted = false;
        this.priority = priority;
    }


    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Date getDueDate() { return dueDate; }
    public boolean isCompleted() { return isCompleted; }
    public int getPriority() { return priority; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
    public void setPriority(int priority) { this.priority = priority; }
}