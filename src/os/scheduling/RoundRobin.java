package os.scheduling;

/*
*
CPU Task Scheduler - Round Robin

The Round Robin Scheduler ensures that every process gets executed cyclically.
This means that tasks that still have remaining execution time after using up their
time quantum are added back to the queue (task_queue) and wait for their next turn
until they complete execution.

This scheduling method is especially useful in time-sharing systems to prevent
process starvation and ensure responsive scheduling.

working:

Each task gets a fixed time quantum to execute.
If a task does not finish within its given quantum, it goes back into the queue.
If a task completes within the quantum, it finishes execution.
The process continues until all tasks are fully executed.

Task    burst time
task1     5
task2     3
task3     8

quantum   2

Round Robin Scheduling:
Task2: start at 2, finish at 9
Task1: start at 0, finish at 12
Task3: start at 4, finish at 16
* */

import java.util.LinkedList;
import java.util.Queue;

class RRTask {
    String name;
    int burst_time;
    int remaining_time;
    Integer start_time;
    Integer finish_time;

    public RRTask(String name, int burst_time) {
        this.name = name;
        this.burst_time = burst_time;
        this.remaining_time = burst_time;
        this.start_time = null;
        this.finish_time = null;
    }
}

// Your task: Complete the round_robin function
public class RoundRobin {
    public static void round_robin(Queue<RRTask> task_queue, int quantum) {
        System.out.println("Round Robin Scheduling:");
        int current_time = 0;

        while (!task_queue.isEmpty()) {
            RRTask task = task_queue.poll();
            if (task.start_time == null) {
                // set task's start_time as current_time
                task.start_time = current_time;
            }
            if (task.remaining_time > quantum) {
                // update current_time and task's remaining_time
                // append the task in the task_queue
                current_time += quantum;
                task.remaining_time = task.remaining_time - quantum;
                task_queue.offer(task);
            } else {
                // update current_time and task's finish_time and remaining_time
                current_time += task.remaining_time;
                task.remaining_time = 0;
                task.finish_time = current_time;
                // print task's details
                System.out.println(task.name + ": start at " + task.start_time + ", finish at " + task.finish_time);
            }
        }
    }

    public static void main(String[] args) {
        Queue<RRTask> task_queue = new LinkedList<>();
        task_queue.add(new RRTask("Task1", 5));
        task_queue.add(new RRTask("Task2", 3));
        task_queue.add(new RRTask("Task3", 8));

        int quantum = 2;
        round_robin(task_queue, quantum);
    }
}
