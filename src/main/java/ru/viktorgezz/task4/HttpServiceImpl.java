package ru.viktorgezz.task4;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class HttpServiceImpl implements HttpService {

    private final ObjectMapper mapper;
    private final HttpClient client;

    public HttpServiceImpl() {
        this.mapper = new ObjectMapper();
        this.client = HttpClient.newBuilder().build();
    }

    @Override
    public String getIp() throws IOException, InterruptedException {
        return fetchJson("https://httpbin.org/ip")
                .path("origin")
                .asText();
    }

    @Override
    public String getUserAgent() throws IOException, InterruptedException {
        return fetchJson("https://httpbin.org/headers")
                .path("headers")
                .path("User-Agent")
                .asText();
    }

    @Override
    public List<String> getRequestHeaders() throws IOException, InterruptedException {
        JsonNode headersNode = fetchJson("https://httpbin.org/headers")
                .path("headers");

        List<String> headers = new ArrayList<>();
        headersNode.fields().forEachRemaining(entry ->
                headers.add(entry.getValue().asText()));

        return headers;
    }

    @Override
    public String getAcceptHeader() throws IOException, InterruptedException {
        return fetchJson("https://httpbin.org/anything", "application/json")
                .path("headers")
                .path("Accept")
                .asText();
    }

    @Override
    public String getHost() throws IOException, InterruptedException {
            return fetchJson("https://httpbin.org/get")
                    .path("headers")
                    .path("Host")
                    .asText();
    }

    private JsonNode fetchJson(String uri) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readTree(response.body());
    }

    private JsonNode fetchJson(String uri, String typeResponse) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .header("Accept", typeResponse)
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readTree(response.body());
    }
}
