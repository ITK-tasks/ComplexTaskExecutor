package example;

import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ComplexTaskExecutor {

    private final int numberOfTasks;

    public ComplexTaskExecutor(int numberOfTasks) {
        this.numberOfTasks = numberOfTasks;
    }

    public void executeTasks(int numberOfTasks) {

        ExecutorService executor = Executors.newFixedThreadPool(numberOfTasks);
        List<Integer> results = new CopyOnWriteArrayList<>();
        CyclicBarrier barrier = new CyclicBarrier(numberOfTasks, () -> {
            int total = results.stream().mapToInt(Integer::intValue).sum();
            System.out.printf("%s. ВСЕ ЗАДАЧИ ВЫПОЛНЕНЫ. Результат: %d.%n", Thread.currentThread().getName(), total);
        });

        for (int i = 0; i < numberOfTasks; i++) {
            int taskId = i;
            executor.submit(() -> {
                ComplexTask task = new ComplexTask(taskId);
                int result = task.execute();
                results.add(result);
                try {
                    System.out.printf("%s ожидает другие потоки. %n", Thread.currentThread().getName());
                    barrier.await();
                } catch (InterruptedException | BrokenBarrierException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}