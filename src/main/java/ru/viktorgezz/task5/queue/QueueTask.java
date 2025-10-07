package ru.viktorgezz.task5.queue;

import ru.viktorgezz.task5.Task;

import java.util.Queue;

public class QueueTask implements Task {

    private final Queue<String> queue;

    private volatile boolean running = false;

    private final StoppageState state;

    public QueueTask(
            Queue<String> queue,
            StoppageState state
            ) {
        this.queue = queue;
        this.state = state;
    }

    @Override
    public void start() {
        if (running) {
            System.out.println("Задача уже запущена.");
            return;
        }

        running = true;
        Thread workerThread = new Thread(new HandlerQueue(queue, this, state));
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
