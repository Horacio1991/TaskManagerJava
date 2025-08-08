package com.devtalles.proyecto.task.view;

import com.devtalles.proyecto.task.controller.TaskController;
import com.devtalles.proyecto.task.exceptions.TaskException;
import com.devtalles.proyecto.task.exceptions.TaskValidationException;
import com.devtalles.proyecto.task.model.Task;

import java.util.Scanner;

public class TaskView {
    private final TaskController taskController;
    private final Scanner scanner;

    public TaskView(TaskController taskController) {
        this.taskController = taskController;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu(){
        while (true) {
            System.out.println("Menu de Tareas:");
            System.out.println("1. Crear tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Actualizar tarea");
            System.out.println("4. Eliminar tarea");
            System.out.println("5. Salir");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (choice) {
                case 1:
                    addTaskView();
                    break;
                case 2:
                    showTaskView();
                    break;
                case 3:
                    updateTaskView();
                    break;
                case 4:
                    removeTaskView();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida, por favor intente de nuevo.");
            }
        }
    }
    public void addTaskView(){

        try{
            Task task = getTaskInput();
            taskController.addTask(task.getId(), task.getTitle(), task.getDescription(), task.getCompleted());
            System.out.println("Tarea agregada exitosamente.");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error al agregar la tarea: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    public void removeTaskView(){
        try {
            System.out.println("Ingrese el ID de la tarea a eliminar:");
            String id = scanner.nextLine();
            this.taskController.removeTask(id);
            System.out.println("Tarea eliminada exitosamente.");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error al eliminar la tarea: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void showTaskView(){
        try {
            System.out.println("Mostrando todas las tareas:");
            this.taskController.showTask();
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error al mostrar las tareas: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    public void updateTaskView(){
        try{
            Task task = getTaskInput();
            taskController.updateTask(task.getId(), task.getTitle(), task.getDescription(), task.getCompleted());
            System.out.println("Tarea actualizada exitosamente.");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error al actualizar la tarea: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    private Task getTaskInput(){
        System.out.println("Ingrese el ID de la tarea:");
        String id = scanner.nextLine();

        System.out.println("Ingrese el título de la tarea:");
        String title = scanner.nextLine();

        System.out.println("Ingrese la descripción de la tarea:");
        String description = scanner.nextLine();

        System.out.println("¿La tarea está completada? (true/false):");
        Boolean completed = Boolean.parseBoolean(scanner.nextLine());

        return new Task(id, title, description, completed);
    }
}
