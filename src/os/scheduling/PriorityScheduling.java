package os.scheduling;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PriorityScheduling {

    class Task {
        String name;
        int burst_time;
        int priority;
        Integer start_time;
        Integer finish_time;

        public Task(String name, int burst_time, int priority) {
            this.name = name;
            this.burst_time = burst_time;
            this.priority = priority;
            this.start_time = null;
            this.finish_time = null;
        }
    }

    public static void priority_scheduling(List<Task> tasks) {
        System.out.println("\nPriority Scheduling (Non-Preemptive):");
        tasks.sort(Comparator.comparingInt(task -> task.priority)); // Sort tasks by priority
        int current_time = 0;

        for (Task task : tasks) {
            task.start_time = current_time;
            current_time += task.burst_time;
            task.finish_time = current_time;
            System.out.println(task.name + " (Priority " + task.priority + "): start at " + task.start_time +
                    ", finish at " + task.finish_time);
        }
    }

    public static void main(String[] args) {
        PriorityScheduling priorityScheduling = new PriorityScheduling();
        List<Task> tasks = new ArrayList<>();
        tasks.add(priorityScheduling.new Task("Task1", 5, 3));
        tasks.add(priorityScheduling.new Task("Task2", 3, 1));
        tasks.add(priorityScheduling.new Task("Task3", 8, 2));

        priority_scheduling(tasks);
    }
}
