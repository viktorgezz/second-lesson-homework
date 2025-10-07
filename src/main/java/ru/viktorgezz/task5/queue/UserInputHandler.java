package ru.viktorgezz.task5.queue;

import ru.viktorgezz.task5.Task;

import java.util.Scanner;

public class UserInputHandler {

    private final Task taskProcessor;
    private final TaskGenerator taskGenerator;
    private final Scanner scanner;

    public UserInputHandler(
            Task taskProcessor,
            TaskGenerator taskGenerator
    ) {
        this.taskProcessor = taskProcessor;
        this.taskGenerator = taskGenerator;
        this.scanner = new Scanner(System.in);
    }

    public void listenForStopCommand() {
        System.out.println("Чтобы остановить, введите 'stop' и нажмите Enter.");
        while (true) {
            if (scanner.nextLine().equalsIgnoreCase("stop")) {
                taskGenerator.stop();
                taskProcessor.stop();
                break;
            }
        }
        scanner.close();
    }
}
