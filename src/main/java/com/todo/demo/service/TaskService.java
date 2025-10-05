package com.todo.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.demo.model.Task;
import com.todo.demo.repository.TaskRepository;

@Service
public class TaskService {
    private final TaskRepository repo;

    @Autowired
    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }
    public Task addTask(String desc){
        Task task = new Task();
        task.setDescription(desc);
        task.setStatus("pending");
        return repo.save(task);
    }
    
    public List<Task> findAllTasks() {
        return repo.findAll();
    }

    public Optional<Task> findTaskById(String id) {
        return repo.findById(id);
    }

    public Task updateTask(String id, String description) {
        Task existingTask = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        existingTask.setDescription(description);
        return repo.save(existingTask);
    }

    public Task completeTask(String id) {
        Task existingTask = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        existingTask.setStatus("completed");
        return repo.save(existingTask);
    }

    public void deleteTask(String id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        repo.deleteById(id);
    }

}
