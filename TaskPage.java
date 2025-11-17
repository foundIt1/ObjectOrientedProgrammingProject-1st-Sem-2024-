/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskPage {
    // main class
    private List<String> pendingTask;
    private List<String> completedTask; // listed to hold task
    int level = 0; // track progress, increse 1 as 1 task has completed

    public TaskPage() {
        pendingTask = new ArrayList<>(); // new array list to add some initial task
        completedTask = new ArrayList<>();// to store completed task

        pendingTask.add("Read an article.");
        pendingTask.add("Complete a quiz.");
        pendingTask.add("Share a climate change fact.");
        pendingTask.add("Turn off lights and unplug electronics when not in use.");
        pendingTask.add("Use reusable bags, bottles, and containers.");
    }

    public void markCompleted(int index) { // obtain arguments from user input
        if (index >= 0 && index < pendingTask.size()) {
            String taskCompleted = pendingTask.remove(index);// removed task from pending list
            completedTask.add(taskCompleted);// add completed task to completed list
            level++;// level increment
            System.out.println("Congratulation, you have completed a task! Level up! New Level:" + level);
        } else if (index == -1) {
            System.out.println("Exiting...");// if user enter 0, exit this program
        } else {
            System.out.println("Invalid Task number.");
        }
    }

    public void displayPendingTask() {
        System.out.println("\nPending Task: ");
        for (int i = 0; i < pendingTask.size(); i++) {// print task number, give numbering of each task task
            System.out.println((i + 1) + ". " + pendingTask.get(i));
        }
    }

    public void displayCompletedTask() {
        System.out.println("\nCompleted Task: ");
        if (completedTask.isEmpty()) {
            System.out.println("No task completed yet.");
        } else {
            for (int i = 0; i < completedTask.size(); i++) { // print all completed task with numbering
                System.out.println((i + 1) + ". " + completedTask.get(i));
            }
        }
    }

    public void TaskMenu() { // a menu, main loop
        Scanner sc = new Scanner(System.in);
        TaskPage taskPage = new TaskPage(); // create instance to call method
        int choice;
        int taskNo;
        System.out.println("Task Menu:");
        System.out.println("1. View Pending Task");
        System.out.println("2. View Completed Task");
        System.out.println("0. Exit");
        System.out.println("\nEnter your choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                while (true) { // continue display updated list of tasks until user enter 0 to exit program
                    taskPage.displayPendingTask();
                    if (!taskPage.pendingTask.isEmpty()) {
                        System.out.println("\nEnter the task number to mark as completed: ");
                        taskNo = sc.nextInt() - 1;
                        if (taskNo == -1) {
                            taskPage.markCompleted(taskNo); // exit program
                            break;
                        } else {
                            taskPage.markCompleted(taskNo);
                            taskPage.displayCompletedTask();// enter task number to mark a task as completed
                        }
                    } else { // if all task have been completed
                        System.out.println("Well done! You have completed all the tasks!");
                        break;
                    }
                }
                break;

            case 2:
                taskPage.displayCompletedTask();
                break;

            case 0:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid choice. Please try again.");
                break;

        }

        //sc.close();
    }

    /*public static void main(String[] args) {
        TaskPage taskPage = new TaskPage(); // create an instance to call a method
        taskPage.TaskMenu();
    }*/

}
