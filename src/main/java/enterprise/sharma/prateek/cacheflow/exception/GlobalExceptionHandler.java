package enterprise.sharma.prateek.cacheflow.exception;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import enterprise.sharma.prateek.cacheflow.dto.ApiError;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	private static final Logger errorLogger = LoggerFactory.getLogger("ERROR_LOGGER");

	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(ProductNotFoundException exception) {
		
		log.error("ProductNotFoundException : "+exception.getMessage());
		errorLogger.error("ProductNotFoundException : "+exception.getMessage());

		return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiError> handleDuplicate(DataIntegrityViolationException exception) {
		
		log.error("DataIntegrityViolationException : "+exception.getMessage());
		errorLogger.error("DataIntegrityViolationException : "+exception.getMessage());

		return buildResponse(HttpStatus.CONFLICT, "A product with the supplied SKU already exists");
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException exception) {
		
		log.error("MethodArgumentNotValidException : "+exception.getMessage());
		errorLogger.error("MethodArgumentNotValidException : "+exception.getMessage());

		String message = exception.getBindingResult().getFieldErrors().stream()
				.map(error -> error.getField() + ": " + error.getDefaultMessage()).findFirst()
				.orElse("Invalid request");

		return buildResponse(HttpStatus.BAD_REQUEST, message);
	}

	private ResponseEntity<ApiError> buildResponse(HttpStatus status, String message) {

		ApiError error = new ApiError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message);

		return ResponseEntity.status(status).body(error);
	}

}
