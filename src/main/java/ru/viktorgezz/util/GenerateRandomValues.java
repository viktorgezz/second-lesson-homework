package ru.viktorgezz.util;

import ru.viktorgezz.task3.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class GenerateRandomValues {

    private static final Random random = new Random();

    private static final List<String> FULL_NAMES = List.of(
            "Иван Петров",
            "Елена Смирнова",
            "Александр Волков",
            "Ольга Кузнецова",
            "Дмитрий Попов",
            "Мария Лебедева",
            "Сергей Козлов",
            "Анна Новикова",
            "Андрей Морозов",
            "Татьяна Павлова",
            "Михаил Соколов",
            "Екатерина Михайлова",
            "Никита Фёдоров",
            "Светлана Виноградова",
            "Владимир Богданов"
    );

    public static final List<String> DEPARTMENTS = List.of(
            "Отдел продаж",
            "Бухгалтерия",
            "IT-отдел",
            "Отдел маркетинга"
    );

    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";


    public static int[] generateIntNums(int size) {
        final int min = Integer.MIN_VALUE;
        final int max = Integer.MAX_VALUE;

        return random.ints(size, min, max).toArray();
    }

    public static ArrayList<Double> generateDoubleArrayList(int size) {
        final double min = -1000.0;
        final double max = 1000.0;

        return random
                .doubles(size, min, max)
                .boxed()
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public static List<Employee> generateEmployees(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> new Employee(
                        FULL_NAMES.get(random.nextInt(FULL_NAMES.size())),
                        random.nextInt(60) + 16,
                        DEPARTMENTS.get(random.nextInt(DEPARTMENTS.size())),
                        70000.0 + (500000.0 - 70000.0) * random.nextDouble()
                ))
                .collect(Collectors.toList());
    }

    public static String generateRandomString(int minLength, int maxLength) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        int targetLength = random.nextInt(minLength, maxLength + 1);

        return random.ints(targetLength, 0, alphabet.length())
                .mapToObj(alphabet::charAt)
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                .toString();
    }

}
