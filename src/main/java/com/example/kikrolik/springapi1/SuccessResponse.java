package com.example.kikrolik.springapi1;

public class SuccessResponse {
    private int status;
    private String message;
    private Number value; 

    public SuccessResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.value = null;
    }

    public SuccessResponse(int status, String message, Number value) {
        this.status = status;
        this.message = message;
        this.value = value;
    }

    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public Number getValue() { return value; }
}