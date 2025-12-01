package com.jhelson.movies.api.dto;

public class ResponseBase<T> {
    private String message;
    private int code; // 0 ok; >0 error de negocio
    private T data;

    public ResponseBase() {}
    public ResponseBase(String message, int code, T data) {
        this.message = message; this.code = code; this.data = data;
    }
    public String getMessage() { return message; }
    public int getCode() { return code; }
    public T getData() { return data; }
    public void setMessage(String message) { this.message = message; }
    public void setCode(int code) { this.code = code; }
    public void setData(T data) { this.data = data; }
}
