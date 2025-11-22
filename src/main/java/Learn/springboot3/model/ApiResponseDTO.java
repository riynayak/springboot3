package Learn.springboot3.model;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ApiResponseDTO<T> {
    LocalDateTime timeStamp;
    private String message;
    private T data;
    private int status;

    public ApiResponseDTO( String message, T t, int status) {
        this.timeStamp = LocalDateTime.now();
        this.message = message;
        this.data = t;
        this.status = status;
    }

    public ApiResponseDTO() {
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setT(T t) {
        this.data = t;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
