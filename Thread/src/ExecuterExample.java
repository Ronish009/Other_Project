import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecuterExample {
    void main() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Submit tasks
        executor.submit(() -> {
            try {
                Thread.sleep(2000);
                System.out.println("Task 1 completed");
            } catch (InterruptedException e) {
                System.out.println("Task 1 interrupted");
                Thread.currentThread().interrupt();
            }
        });

        executor.submit(() -> {
            try {
                Thread.sleep(4000);
                System.out.println("Task 2 completed");
            } catch (InterruptedException e) {
                System.out.println("Task 2 interrupted");
                Thread.currentThread().interrupt();
            }
        });

        executor.shutdown();

        boolean tasksFinished = executor.awaitTermination(3, TimeUnit.SECONDS);
        if (tasksFinished) {
            System.out.println("All tasks completed within the timeout.");
        } else {
            System.out.println("Timeout occurred before all tasks finished.");
        }

    }
}