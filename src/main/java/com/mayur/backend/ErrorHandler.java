package com.mayur.backend;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError invalid(MethodArgumentNotValidException e) {

        var field = e.getBindingResult().getFieldErrors().get(0);

        return new ApiError(
                field.getField() + " " + field.getDefaultMessage()
        );
    }
}