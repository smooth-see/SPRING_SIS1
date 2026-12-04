package com.example.carrental.exception;

import io.swagger.v3.oas.annotations.media.Schema;

public class ErrorResponse {
    @Schema(description = "HTTP error status", example = "404")
    private int status;

    @Schema(description = "Error description", example = "Car with id 999 not found")
    private String message;

    public ErrorResponse(int status, String message){
        this.status = status;
        this.message = message;
    }

    public int getStatus(){
        return status;
    }

    public String getMessage(){
        return message;
    }
}
