package lk.tech.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import lk.tech.dto.ProductInfoDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
@RequiredArgsConstructor
public class RozetkaWebClient {

    private final String ROZETKA_URL = "http://localhost:8181/api/product";

    private final ObjectMapper objectMapper;

    public ProductInfoDto getData(String productUrl) {
        try (HttpClient client = HttpClient.newHttpClient()) {

            URI uri = URI.create(ROZETKA_URL + "?url=" + productUrl);
            HttpRequest request = HttpRequest.newBuilder().uri(uri).GET().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            String body = response.body();

            return objectMapper.readValue(body, ProductInfoDto.class);
        } catch (Exception e) {
            return null;
        }
    }
}
