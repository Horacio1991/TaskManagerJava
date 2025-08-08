package com.devtalles.proyecto.task.controller;

import com.devtalles.proyecto.task.exceptions.TaskException;
import com.devtalles.proyecto.task.exceptions.TaskValidationException;
import com.devtalles.proyecto.task.model.Task;
import com.devtalles.proyecto.task.model.TaskRepository;

import java.util.List;

public class TaskController {
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void addTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        Task task = new Task(id, title, description, completed);
        this.taskRepository.save(task);
        System.out.println("Task added: " + task);
    }

    public void removeTask(String id) throws TaskValidationException, TaskException {
        if(id==null || id.isEmpty()) {
            throw new TaskValidationException("Task ID cannot be null or empty");
        }
        this.taskRepository.remove(id);
    }

    public void showTask() throws TaskValidationException, TaskException {
        List<Task> tasks = this.taskRepository.findAll();
        if(tasks.isEmpty()){
            throw new TaskValidationException("No tasks found");
        }
        for(Task task: tasks){
            System.out.println(task);
        }
    }

    public void updateTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        Task updateTask = new Task(id, title, description, completed);
        this.taskRepository.updateTask(updateTask);
    }

    private void validateTaskData(String id, String title, String description, Boolean completed) throws TaskValidationException {
        if (id == null || id.isEmpty()) {
            throw new TaskValidationException("Task ID cannot be null or empty");
        }
        if (title == null || title.isEmpty()) {
            throw new TaskValidationException("Task title cannot be null or empty");
        }
        if (description == null || description.isEmpty()) {
            throw new TaskValidationException("Task description cannot be null or empty");
        }
        if (completed == null) {
            throw new TaskValidationException("Task completion status cannot be null");
        }
    }

}
