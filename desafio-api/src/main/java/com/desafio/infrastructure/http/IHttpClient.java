package com.desafio.infrastructure.http;

public interface IHttpClient {
    <T> T get(String url, Class<T> responseType);
    <T> T post(String url, Object body, Class<T> responseType);
}