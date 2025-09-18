package com.example.bff.exception;

import com.example.bff.dto.ErrorResponseDto;
import io.grpc.StatusRuntimeException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationException(MethodArgumentNotValidException ex, WebRequest request) {
        StringBuilder message = new StringBuilder("Validation failed: ");
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            message.append(error.getField()).append(" - ").append(error.getDefaultMessage()).append("; ");
        }

        ErrorResponseDto errorResponse = new ErrorResponseDto();
        errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
        errorResponse.setMessage(message.toString());
        errorResponse.setPath(request.getDescription(false).replace("uri=", ""));
        errorResponse.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(StatusRuntimeException.class)
    public ResponseEntity<ErrorResponseDto> handleGrpcException(StatusRuntimeException ex, WebRequest request) {
        ErrorResponseDto errorResponse = new ErrorResponseDto();

        switch (ex.getStatus().getCode()) {
            case NOT_FOUND:
                errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
                errorResponse.setMessage("Resource not found: " + ex.getStatus().getDescription());
                break;
            case INVALID_ARGUMENT:
                errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
                errorResponse.setMessage("Invalid request: " + ex.getStatus().getDescription());
                break;
            case UNAVAILABLE:
                errorResponse.setStatus(HttpStatus.SERVICE_UNAVAILABLE.value());
                errorResponse.setMessage("Service unavailable: " + ex.getStatus().getDescription());
                break;
            case UNIMPLEMENTED:
                errorResponse.setStatus(HttpStatus.NOT_IMPLEMENTED.value());
                errorResponse.setMessage("Service method not implemented: " + ex.getStatus().getDescription());
                break;
            default:
                errorResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
                errorResponse.setMessage("Service error: " + ex.getStatus().getDescription());
                break;
        }

        errorResponse.setPath(request.getDescription(false).replace("uri=", ""));
        errorResponse.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return ResponseEntity.status(errorResponse.getStatus()).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericException(Exception ex, WebRequest request) {
        ErrorResponseDto errorResponse = new ErrorResponseDto();
        errorResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        errorResponse.setMessage("An unexpected error occurred: " + ex.getMessage());
        errorResponse.setPath(request.getDescription(false).replace("uri=", ""));
        errorResponse.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
