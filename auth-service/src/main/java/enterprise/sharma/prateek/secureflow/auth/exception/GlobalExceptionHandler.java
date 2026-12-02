package enterprise.sharma.prateek.secureflow.auth.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import enterprise.sharma.prateek.secureflow.common.dto.ApiResponse;
import enterprise.sharma.prateek.secureflow.common.exception.BusinessException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger ERROR_LOGGER = LoggerFactory.getLogger("ERROR_LOGGER");

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException ex) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(ex.getMessage()));
	}

	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<ApiResponse<Void>> handleBadCredentials(BadCredentialsException ex) {

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.failure("Invalid email or password"));
	}

	@ExceptionHandler(DisabledException.class)
	public ResponseEntity<ApiResponse<Void>> handleDisabled(DisabledException ex) {

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.failure("Account is disabled"));
	}

	@ExceptionHandler(LockedException.class)
	public ResponseEntity<ApiResponse<Void>> handleLocked(LockedException ex) {

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.failure("Account is locked"));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {

		String message = ex.getBindingResult().getFieldErrors().stream()
				.map(error -> error.getField() + ": " + error.getDefaultMessage()).findFirst()
				.orElse("Validation failed");

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(message));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Void>> handleGeneric(Exception ex) {

		ERROR_LOGGER.error("Unhandled exception in Auth Service", ex);

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(ApiResponse.failure("An internal error occurred"));
	}

}
