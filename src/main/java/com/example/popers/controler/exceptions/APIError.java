package com.example.popers.controler.exceptions;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;


@Data
public class APIError {
    private String message;

    private HttpStatus status;

    private LocalDateTime timestamp;

}
