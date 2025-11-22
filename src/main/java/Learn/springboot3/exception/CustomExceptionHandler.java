package Learn.springboot3.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<HashMap<String, Object>> handleResourceNotFoundException(ResourceNotFoundException ex){
        HashMap<String, Object> body = new HashMap<>();
        body.put("timeStamp", LocalDateTime.now());
        body.put("error", HttpStatus.NOT_FOUND.value());
        body.put("errorMessage", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);


    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<HashMap<String, Object>> handleException(Exception ex){
        HashMap<String, Object> body = new HashMap<>();
        body.put("timeStamp", LocalDateTime.now());
        body.put("error", HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.put("errorMessage", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);


    }
}
