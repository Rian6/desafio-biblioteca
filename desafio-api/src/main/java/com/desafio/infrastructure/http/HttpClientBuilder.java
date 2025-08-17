package com.desafio.infrastructure.http;

public class HttpClientBuilder {

    private String baseUrl;
    private int timeout;
    private boolean followRedirects;

    public static HttpClientBuilder create() {
        return new HttpClientBuilder();
    }

    public HttpClientBuilder baseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
        return this;
    }

    public HttpClientBuilder timeout(int timeout) {
        this.timeout = timeout;
        return this;
    }

    public HttpClientBuilder followRedirects(boolean followRedirects) {
        this.followRedirects = followRedirects;
        return this;
    }

    public IHttpClient build() {
        return new HttpClientAdapter(baseUrl, timeout, followRedirects);
    }
}
