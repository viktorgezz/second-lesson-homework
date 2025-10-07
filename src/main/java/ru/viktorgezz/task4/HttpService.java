package ru.viktorgezz.task4;

import java.io.IOException;
import java.util.List;

public interface HttpService {

    String getIp() throws IOException, InterruptedException;

    String getUserAgent() throws IOException, InterruptedException;

    List<String> getRequestHeaders() throws IOException, InterruptedException;

    String getAcceptHeader() throws IOException, InterruptedException;

    String getHost() throws IOException, InterruptedException;

}
