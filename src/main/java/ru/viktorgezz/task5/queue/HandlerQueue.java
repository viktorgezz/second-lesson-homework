package ru.viktorgezz.task5.queue;

import java.util.Queue;

public class HandlerQueue implements Runnable{

    private final Queue<String> queue;
    private final QueueTask task;
    private final StoppageState state;

    public HandlerQueue(
            Queue<String> queue,
            QueueTask task,
            StoppageState state
            ) {
        this.queue = queue;
        this.task = task;
        this.state = state;
    }

    @Override
    public void run() {
        System.out.println("--> Процесс обработки запущен.");
        while (task.isRunning()) {
            synchronized (state.getLock()) {
                while (state.isPaused() && task.isRunning()) {
                    try {
                        state.getLock().wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        task.stop();
                    }
                }
            }

            String data;
            synchronized (queue) {
                while (queue.isEmpty() && task.isRunning()) {
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("Поток был прерван и останавливается.");
                        task.stop();
                    }
                }

                if (!task.isRunning()) {
                    break;
                }

                data = queue.poll();
            }

            if (data != null) {
                process(data);
                System.out.println("Куча: " + queue);
            }
        }
        System.out.println("<-- Процесс обработки остановлен.");
    }

    private void process(String data) {
        System.out.printf("...Обработка данных: [%s]%n", data);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
