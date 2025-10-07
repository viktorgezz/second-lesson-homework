package ru.viktorgezz.task5.queue;

import ru.viktorgezz.util.GenerateRandomValues;

import java.util.Queue;

public class TaskGenerator implements Runnable{

    private final Queue<String> queue;
    private volatile boolean running = true;

    public TaskGenerator(Queue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        System.out.println("--> Генератор задач запущен.");
        while (running) {
            try {
                String data = GenerateRandomValues.generateRandomString(3, 10);
                String data1 = GenerateRandomValues.generateRandomString(3, 10);
                synchronized (queue) {
                    queue.add(data);
                    queue.add(data1);
                    System.out.println("Добавлена задача: " + data);
                    System.out.println("Добавлена задача: " + data1);
                    queue.notify();
                }
                Thread.sleep(1000);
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
}
