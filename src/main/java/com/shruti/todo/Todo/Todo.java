package com.shruti.todo.Todo;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


 @Entity
 @Data
public class Todo {
     @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;


    @NotBlank(message = "Title is required")
     @Size(min=3, max=100)
    private String title;


    private String description;


    @Enumerated(EnumType.STRING)
    private Status status=Status.PENDING;
    private LocalDateTime createdAt=LocalDateTime.now();

    public enum Status{
           PENDING,DONE;
 
       }

        public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}
