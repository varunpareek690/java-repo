package com.todo.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.todo.demo.model.Task;


public interface TaskRepository extends MongoRepository<Task, String>{
    
}
