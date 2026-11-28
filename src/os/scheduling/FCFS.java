package os.scheduling;

// FCFS : First Come First Served CPU Scheduling algorithm

/*
The First-Come, First-Served (FCFS) scheduling algorithm is the simplest scheduling technique
 used in operating systems and process management.
 Under FCFS, tasks execute in the exact order they arrive in the system, without any preemption.

How FCFS Scheduling Works
Tasks are scheduled in arrival order → The first task that enters the system starts execution immediately.
Each task runs until completion → A task uses the CPU until it finishes.
The next task begins only after the previous task completes.
Start and finish times for each task must be recorded.

Let’s assume we have 3 tasks arriving in the system:
task   burst (execution time)
task1   5 unit
task2   3 unit
task3   8 unit

output:

FCFS Scheduling:
Task1: start at 0, finish at 5
Task2: start at 5, finish at 8
Task3: start at 8, finish at 16
* */

import java.util.*;

class Task {
    String name;
    int burst_time;
    Integer start_time;
    Integer finish_time;

    public Task(String name, int burst_time) {
        this.name = name;
        this.burst_time = burst_time;
        this.start_time = null;
        this.finish_time = null;
    }
}

// Your task: Implement the FCFS function below
public class FCFS {
    public static void fcfs(List<Task> tasks) {
        System.out.println("FCFS Scheduling:");
        int current_time = 0;  // Track current execution time

        for (Task task : tasks) {
            // Assign start_time
            task.start_time = current_time;
            // Update current_time
            current_time += task.burst_time;
            // Assign finish_time
            task.finish_time = current_time;
            // Print the start and finish times for each task
            System.out.println(task.name + ": start at " + task.start_time + ", finish at " + task.finish_time);
        }
    }

    public static void main(String[] args) {
        List<Task> tasks = Arrays.asList(
                new Task("Task1", 5),
                new Task("Task2", 3),
                new Task("Task3", 8)
        );

        fcfs(tasks);  // Run your function to test it!
    }
}

