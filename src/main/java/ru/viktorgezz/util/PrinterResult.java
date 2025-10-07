package ru.viktorgezz.util;

public class PrinterResult {

    public static <T> void printResult(String message, T result) {
        System.out.println(message + " " + result);
    }
}
