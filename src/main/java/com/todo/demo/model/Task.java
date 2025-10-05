package com.todo.demo.model;

import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Document(collection="tasks")
public class Task {
    @Id
    private String id;
    private String description;
    private String status = "pending";
}
