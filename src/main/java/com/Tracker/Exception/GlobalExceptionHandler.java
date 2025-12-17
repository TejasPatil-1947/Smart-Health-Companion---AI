package com.Tracker.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<ApiError> handleEmailNotFoundException(EmailNotFoundException  e){
        ApiError apiError = new ApiError(
                HttpStatus.NOT_FOUND.value(), e.getMessage()
        );
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<ApiError> handlePasswordIncorrectException(InvalidPasswordException  e){
        ApiError apiError = new ApiError(
                HttpStatus.BAD_REQUEST.value(), e.getMessage()
        );
        return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserIdNotFoundException.class)
    public ResponseEntity<ApiError> handleUserIdNotFoundException(UserIdNotFoundException  e){
        ApiError apiError = new ApiError(
                HttpStatus.NOT_FOUND.value(), e.getMessage()
        );
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(VitalWithIdNotFoundException.class)
    public ResponseEntity<ApiError> handleVitalNotFoundWithId(VitalWithIdNotFoundException  e){
        ApiError apiError = new ApiError(
                HttpStatus.NOT_FOUND.value(), e.getMessage()
        );
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(MedicineNotFoundException.class)
    public ResponseEntity<ApiError> handleMedicineNotFound(MedicineNotFoundException  e){
        ApiError apiError = new ApiError(
                HttpStatus.NOT_FOUND.value(), e.getMessage()
        );
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(LogNotFoundException.class)
    public ResponseEntity<ApiError> handleLogNotFound(LogNotFoundException  e){
        ApiError apiError = new ApiError(
                HttpStatus.NOT_FOUND.value(), e.getMessage()
        );
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
    }






}
