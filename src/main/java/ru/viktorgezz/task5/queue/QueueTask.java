package ru.viktorgezz.task5.queue;

import ru.viktorgezz.task5.Task;

import java.util.Queue;

public class QueueTask implements Task {

    private final Queue<String> queue;

    private volatile boolean running = false;

    public QueueTask(Queue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void start() {
        if (running) {
            System.out.println("Задача уже запущена.");
            return;
        }

        running = true;
        Thread workerThread = new Thread(new HandlerQueue(queue, this));
        workerThread.start();
    }

    @Override
    public void stop() {
        if (!running) {
            System.out.println("Задача уже остановлена.");
            return;
        }

        System.out.println("Остановка задачи...");
        running = false;

        synchronized (queue) {
            queue.notifyAll();
        }
    }

    boolean isRunning() {
        return running;
    }
}
