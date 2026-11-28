package os.scheduling;

import java.util.*;

public class CpuScheduler {

    class Task {
        /** Represents a Process/Task for CPU Scheduling */
        String name;
        int burst_time;
        int priority;
        int remaining_time;
        Integer start_time;
        Integer finish_time;

        public Task(String name, int burst_time, int priority) {
            // Define name, burst_time, priority, remaining_time, start_time, and finish_time
            this.name = name;
            this.burst_time = burst_time;
            this.priority = priority;
            this.start_time = null;
            this.finish_time = null;
            this.remaining_time = burst_time;
        }

        @Override
        public String toString() {
            return name + "(burst=" + burst_time + ", priority=" + priority + ")";
        }
    }

    public List<CpuScheduler.Task> tasks;

    public List<CpuScheduler.Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<CpuScheduler.Task> tasks) {
        this.tasks = tasks;
    }

    public CpuScheduler() {
        this.tasks = new ArrayList<>(); // List of tasks
    }

    public void get_user_tasks(Scanner scanner) {
        /** Takes user input to create Task objects */
        System.out.print("Enter the number of tasks: ");
        int num_tasks = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < num_tasks; i++) {
            System.out.print("Enter name for Task " + (i + 1) + ": ");
            String name = scanner.nextLine();
            System.out.print("Enter burst time for " + name + ": ");
            int burst_time = scanner.nextInt();
            System.out.print("Enter priority for " + name + " (lower number = higher priority): ");
            int priority = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            // Create Task instance and add to the tasks list
            CpuScheduler.Task task = new CpuScheduler().new Task(name, burst_time, priority);
            tasks.add(task);
        }
    }

    public void reset_tasks() {
        /** Resets time variables before re-running scheduling */
        for (CpuScheduler.Task task : tasks) {
            task.remaining_time = task.burst_time;
            task.start_time = null;
            task.finish_time = null;
        }
    }

    public void fcfs() {
        /** Implements First-Come, First-Serve (FCFS) Scheduling */
        System.out.println("\nRunning First-Come, First-Serve (FCFS) Scheduling:");
        int current_time = 0;
        // Loop through tasks and assign start_time and finish_time
        for(CpuScheduler.Task task: tasks){
            task.start_time = current_time;
            current_time += task.burst_time;
            task.finish_time = current_time;
            System.out.println(task.name + ": start at " + task.start_time + ", finish at " + task.finish_time);
        }
    }

    public void round_robin(int quantum) {
        System.out.println("\nRunning Round Robin Scheduling:");
        Queue<Task> task_queue = new LinkedList<>(tasks);
        int current_time = 0;

        while (!task_queue.isEmpty()) {
            Task task = task_queue.poll();

            if (task.start_time == null) {
                task.start_time = current_time;
            }
            if (task.remaining_time > quantum) {
                current_time += quantum;
                task.remaining_time -= quantum;
                task_queue.add(task);
                System.out.println(task.name + " partially complete. Remaining burst time: " + task.remaining_time);
            } else {
                current_time += task.remaining_time;
                task.remaining_time = 0;
                task.finish_time = current_time;
                System.out.println(task.name + ": start at " + task.start_time + ", finish at " + task.finish_time);
            }
        }
    }

    public void priority_scheduling() {
        /** Implements Non-Preemptive Priority Scheduling */
        System.out.println("\nRunning Priority Scheduling:");

        // Sort tasks based on priority and execute them
        tasks.sort(Comparator.comparingInt(task -> task.priority));

        int current_time = 0;

        for(Task task: tasks){
            task.start_time = current_time;
            current_time += task.burst_time;
            task.finish_time = current_time;
            System.out.println(task.name + " (Priority " + task.priority + "): start at " + task.start_time +
                    ", finish at " + task.finish_time);
        }

    }

    public void main() {
        /** Menu system to allow user to select scheduling algorithm */
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose a Scheduling Algorithm:");
            System.out.println("1. First-Come, First-Serve (FCFS)");
            System.out.println("2. Round Robin (RR)");
            System.out.println("3. Priority Scheduling (Non-Preemptive)");
            System.out.println("4. Exit");

            System.out.print("Enter your choice (1-4): ");
            String choice = scanner.nextLine();
            reset_tasks();

            switch (choice) {
                case "1":
                    fcfs();
                    break;
                case "2":
                    System.out.print("Enter time quantum for Round Robin: ");
                    int quantum = scanner.nextInt();
                    scanner.nextLine();
                    round_robin(quantum);
                    break;
                case "3":
                    priority_scheduling();
                    break;
                case "4":
                    System.out.println("Exiting CPU Task Scheduler. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please enter a valid option.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CpuScheduler scheduler = new CpuScheduler();
        scheduler.get_user_tasks(scanner);
        scheduler.main();
        scanner.close();
    }
}

/*

Enter the number of tasks: 3
Enter name for Task 1: task1
Enter burst time for task1: 5
Enter priority for task1 (lower number = higher priority): 2
Enter name for Task 2: task2
Enter burst time for task2: 3
Enter priority for task2 (lower number = higher priority): 1
Enter name for Task 3: task3
Enter burst time for task3: 8
Enter priority for task3 (lower number = higher priority): 3

Choose a Scheduling Algorithm:
1. First-Come, First-Serve (FCFS)
2. Round Robin (RR)
3. Priority Scheduling (Non-Preemptive)
4. Exit
Enter your choice (1-4): 1

Running First-Come, First-Serve (FCFS) Scheduling:
task1: start at 0, finish at 5
task2: start at 5, finish at 8
task3: start at 8, finish at 16

Choose a Scheduling Algorithm:
1. First-Come, First-Serve (FCFS)
2. Round Robin (RR)
3. Priority Scheduling (Non-Preemptive)
4. Exit
Enter your choice (1-4): 3

Running Priority Scheduling:
task2 (Priority 1): start at 0, finish at 3
task1 (Priority 2): start at 3, finish at 8
task3 (Priority 3): start at 8, finish at 16

Choose a Scheduling Algorithm:
1. First-Come, First-Serve (FCFS)
2. Round Robin (RR)
3. Priority Scheduling (Non-Preemptive)
4. Exit
Enter your choice (1-4): 2
Enter time quantum for Round Robin: 3

Running Round Robin Scheduling:
task2: start at 0, finish at 3
task1: start at 3, finish at 11
task3: start at 6, finish at 16

Choose a Scheduling Algorithm:
1. First-Come, First-Serve (FCFS)
2. Round Robin (RR)
3. Priority Scheduling (Non-Preemptive)
4. Exit

* */
