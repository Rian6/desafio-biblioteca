package com.desafio.infrastructure.http;

import org.springframework.web.client.RestTemplate;

public class HttpClientAdapter implements IHttpClient {

    private final String baseUrl;
    private final RestTemplate restTemplate;

    public HttpClientAdapter(String baseUrl, int timeout, boolean followRedirects) {
        this.baseUrl = baseUrl;
        this.restTemplate = new RestTemplate();
    }

    @Override
    public <T> T get(String url, Class<T> responseType) {
        return restTemplate.getForObject(url, responseType);
    }

    @Override
    public <T> T post(String url, Object body, Class<T> responseType) {
        return restTemplate.postForObject(baseUrl + url, body, responseType);
    }
}
