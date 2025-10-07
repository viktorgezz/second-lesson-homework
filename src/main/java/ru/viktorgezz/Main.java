package ru.viktorgezz;

import ru.viktorgezz.task1.RunnableTask1;
import ru.viktorgezz.task2.RunnableTask2;
import ru.viktorgezz.task3.RunnableTask3;
import ru.viktorgezz.task4.RunnableTask4;
import ru.viktorgezz.task5.queue.QueueTask;
import ru.viktorgezz.task5.queue.RunnableQueueTask5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Class<?>> launches = List.of(
                RunnableTask1.class,
                RunnableTask2.class,
                QueueTask.class,
                RunnableTask3.class,
                RunnableTask4.class,
                RunnableQueueTask5.class
                );

        launches.forEach(task -> {
            try {
                Method mainMethod = task.getMethod("main", String[].class);
                mainMethod.invoke(null, (Object) new String[]{});
            } catch (NoSuchMethodException e) {
                System.out.printf("У класса: %s не обнаружен метод static void main(String[] args)%n", task.getName());
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (NullPointerException e) {
            }
        });
    }
}
