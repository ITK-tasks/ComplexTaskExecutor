package example;

import java.util.Random;

public class ComplexTask {

    private final int taskId;
    private int result;

    public ComplexTask(int taskId) {
        this.taskId = taskId;
    }

    public int execute() {
        try {
            System.out.printf("%s выполняет задачу № %d.%n", Thread.currentThread().getName(), taskId);
            Thread.sleep(500 + new Random().nextInt(1000));
            result = taskId;
            System.out.printf("%s выполнил задачу № %d. Результат: %d.%n", Thread.currentThread().getName(),
                    taskId, result);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return result;
    }
}