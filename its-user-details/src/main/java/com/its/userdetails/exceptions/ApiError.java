package com.its.userdetails.exceptions;

import java.time.Instant;

public class ApiError {
    private Instant timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    public static ApiError of(int status, String error, String message, String path) {
        ApiError a = new ApiError();
        a.timestamp = Instant.now();
        a.status = status;
        a.error = error;
        a.message = message;
        a.path = path;
        return a;
    }

    public Instant getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMessage() { return message; }
    public String getPath() { return path; }
}
