package com.apispringboot.crud_springboot;

import java.time.LocalDateTime;
import lombok.Data;

//classe représentant les détails d'une erreur d'API.

@Data
public class ApiError {
    private String message;
    private String details;
    private LocalDateTime timestamp;
}
