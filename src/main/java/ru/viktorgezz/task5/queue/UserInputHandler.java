package ru.viktorgezz.task5.queue;

import ru.viktorgezz.task5.Task;

import java.util.Scanner;

public class UserInputHandler {

    private final Task taskProcessor;
    private final TaskGenerator taskGenerator;
    private final StoppageState state;
    private final Scanner scanner;

    public UserInputHandler(
            Task taskProcessor,
            TaskGenerator taskGenerator,
            StoppageState state
    ) {
        this.taskProcessor = taskProcessor;
        this.taskGenerator = taskGenerator;
        this.scanner = new Scanner(System.in);
        this.state = state;
    }

    public void startListening() {
        while (true) {
            synchronized (state.getLock()) {
                while (!state.isPaused()) {
                    try {
                        state.getLock().wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }

            System.out.println("\n--- Процесс приостановлен ---");
            System.out.println("Введите 'продолжить' для возобновления или 'стоп' для завершения:");
            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("стоп")) {
                stopApplication();
                break;
            } else {
                System.out.println("Возобновление работы...");
                resumeApplication();
            }
        }
        scanner.close();
    }

    private void stopApplication() {
        synchronized (state.getLock()) {
            taskGenerator.stop();
            taskProcessor.stop();
            state.setPaused(false);
            state.getLock().notifyAll();
        }
    }

    private void resumeApplication() {
        synchronized (state.getLock()) {
            state.setPaused(false);
            state.getLock().notifyAll();
        }
    }
}
