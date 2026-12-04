package com.example.todo_api.service;

import com.example.todo_api.dto.TaskRequest;
import com.example.todo_api.entity.Task;
import com.example.todo_api.exception.ResourceNotFoundException;
import com.example.todo_api.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE TASK
    public Task createTask(TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        task.setPriority(request.getPriority());

        return taskRepository.save(task);
    }

    // GET ALL TASKS
    public List<Task> getAllTasks() {

        return taskRepository.findAll();
    }

    // GET TASK BY ID
    public Task getTaskById(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Task not found with ID: " + id
                    )
                );
    }

    // UPDATE TASK
    public Task updateTask(Long id, TaskRequest request) {

        Task task = getTaskById(id);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        task.setPriority(request.getPriority());

        return taskRepository.save(task);
    }

    // DELETE TASK
    public void deleteTask(Long id) {

        Task task = getTaskById(id);

        taskRepository.delete(task);
    }

    // MARK TASK AS COMPLETED
    public Task completeTask(Long id) {

        Task task = getTaskById(id);

        task.setCompleted(true);

        return taskRepository.save(task);
    }
}