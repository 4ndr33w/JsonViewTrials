package test.json_view.demo.exception.handler;

import lombok.extern.slf4j.Slf4j;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import test.json_view.demo.exception.businessException.OrderNotFoundException;
import test.json_view.demo.exception.businessException.ProductNotFoundException;
import test.json_view.demo.exception.businessException.UserNotFoundException;
import test.json_view.demo.exception.dto.ErrorResponseDto;

import java.util.HashMap;
import java.util.Map;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDto> handleException(Exception e) {
		log.error("ERROR: Сработало исключение: {}; {}", e.getClass(), e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDto("Invalid request"));
	}
	
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ErrorResponseDto> handleException(OrderNotFoundException e) {
		log.error("ERROR: Сработало исключение: {}; {}", e.getClass(), e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDto("Не найден заказ"));
	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponseDto> handleException(UserNotFoundException e) {
		log.error("ERROR: Сработало исключение: {}; {}", e.getClass(), e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDto("Не найден пользователь"));
	}
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResponseDto> handleException(ProductNotFoundException e) {
		log.error("ERROR: Сработало исключение: {}; {}", e.getClass(), e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDto("Не найден продукт"));
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleException(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();
		errors.put("message", "Некорректный запрос");
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			String field = error.getField();
			String message = error.getDefaultMessage();
			errors.put(field, message);
		});
		log.error("ERROR: Сработало исключение: {}; {}", ex.getClass(), ex.getMessage());
		return ResponseEntity.badRequest().body(errors);
	}
	
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponseDto> handleException(ConstraintViolationException ex) {
		log.error("ERROR: Сработало исключение: {}; {}", ex.getClass(), ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDto("Bad request"));
	}
}