package ru.viktorgezz.task5.queue;

import ru.viktorgezz.util.GenerateRandomValues;

import java.util.Queue;

public class TaskGenerator implements Runnable {

    private final Queue<String> queue;
    private final StoppageState state;
    private volatile boolean running = true;

    public TaskGenerator(
            Queue<String> queue,
            StoppageState state
    ) {
        this.queue = queue;
        this.state = state;
    }

    @Override
    public void run() {
        System.out.println("--> Генератор задач запущен.");
        while (running) {
            try {
                for (int i = 0; i < 10 && running; i++) {
                    generateAndAddTask();
                    generateAndAddTask();
                    Thread.sleep(1000);
                }

                if (!running) {
                    break;
                }

                suspendRun();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("<-- Генератор задач остановлен.");
    }

    public void stop() {
        this.running = false;
    }

    private void suspendRun() {
        try {
            synchronized (state.getLock()) {
                System.out.println("\n--> Генератор приостановлен. Ожидание команды...");
                state.setPaused(true);
                state.getLock().notify();

                while (state.isPaused() && running) {
                    state.getLock().wait();
                }
                System.out.println("--> Генератор возобновляет работу...");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void generateAndAddTask() {
        String data = GenerateRandomValues.generateRandomString(3, 10);
        synchronized (queue) {
            queue.add(data);
            System.out.println("Добавлена задача: " + data);
            queue.notify();
        }
    }
}
