package ru.viktorgezz.task4;

import java.io.IOException;

import static ru.viktorgezz.util.PrinterResult.printResult;

public class RunnableTask4 {

    public static void main(String[] args) {
        HttpService httpService = new HttpServiceImpl();

        try {
            System.out.println("\n----------");
            printResult(
                    "1. Назначение IP адреса:",
                    httpService.getIp()
            );
            printResult(
                    "2. Значение идентификационной строки приложения:",
                    httpService.getUserAgent()
            );
            printResult(
                    "3. Заголовки запроса в виде списка значений:",
                    httpService.getRequestHeaders()
            );
            printResult(
                    "4. Допустимые типы ответа:",
                    httpService.getAcceptHeader()
            );
            printResult(
                    "5. значение хоста сервера:",
                    httpService.getHost()
                    );
            System.out.println("----------");

        } catch (IOException | InterruptedException e) {
            System.err.printf("Сообщение о ошибке: %s", e.getMessage());
        }
    }
}
