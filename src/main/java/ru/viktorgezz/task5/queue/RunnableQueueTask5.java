package ru.viktorgezz.task5.queue;

import ru.viktorgezz.task5.Task;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RunnableQueueTask5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(
                "Введите 1 для начала выполнения таски\n" +
                "Введите 2 для выхода из программы"
        );

        if (scanner.nextLine().equalsIgnoreCase("1")) {
            runApplication();
        }

        scanner.close();
        System.out.println("Программа завершена.");
    }

    private static void runApplication() {
        final Queue<String> taskQueue = new LinkedList<>();
        final StoppageState state = new StoppageState();

        final Task taskProcessor = new QueueTask(taskQueue, state);
        final TaskGenerator taskGenerator = new TaskGenerator(taskQueue, state);
        final UserInputHandler inputHandler = new UserInputHandler(taskProcessor, taskGenerator,state);

        taskProcessor.start();
        new Thread(taskGenerator).start();

        inputHandler.startListening();
    }

}
