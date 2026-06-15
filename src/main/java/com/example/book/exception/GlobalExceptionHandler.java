package com.example.book.exception;

import com.example.book.constant.error.ErrorCodes;
import com.example.book.constant.error.ErrorMessages;
import com.example.book.constant.type.MessageTypes;
import com.example.book.dto.error.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGeneralException(Exception ex) {
        ErrorResponseDto errorResponse =
                new ErrorResponseDto(ErrorCodes.INTERNAL_SERVER_ERROR, MessageTypes.ERROR,
                        ErrorMessages.INTERNAL_SERVER);
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorResponseDto> handleNullPointerException(NullPointerException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ErrorCodes.NULL_VALUE_ERROR,
                MessageTypes.ERROR,
                String.format(ErrorMessages.NULL_VALUE,
                        ex.getMessage() != null ? ex.getMessage() : ErrorMessages.UNEXPECTED_NULL)
        );
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto>handleValidationException(MethodArgumentNotValidException ex){
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> String.format(ErrorMessages.VALIDATION_FIELD_FORMAT,
                        error.getField(), error.getDefaultMessage()))
                .collect(Collectors.joining(ErrorMessages.VALIDATION_DELIMITER));

        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ErrorCodes.VALIDATION_ERROR,   // add this error code, or reuse an existing one
                MessageTypes.ERROR,
                errorMessage
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto>handleResourceNotFoundException(ResourceNotFoundException ex){
        ErrorResponseDto errorResponse= new ErrorResponseDto(ErrorCodes.NOT_FOUND
        , MessageTypes.ERROR, ex.getMessage());
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

}
