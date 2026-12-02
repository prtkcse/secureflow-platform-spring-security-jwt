package enterprise.sharma.prateek.secureflow.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import enterprise.sharma.prateek.secureflow.auth.dto.AuthResponse;
import enterprise.sharma.prateek.secureflow.auth.dto.LoginRequest;
import enterprise.sharma.prateek.secureflow.auth.dto.RegisterRequest;
import enterprise.sharma.prateek.secureflow.auth.dto.UserResponse;
import enterprise.sharma.prateek.secureflow.auth.service.AuthService;
import enterprise.sharma.prateek.secureflow.common.dto.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {

		this.authService = authService;
	}

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {

		UserResponse response = authService.register(request);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.success("User registered successfully", response));
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {

		AuthResponse response = authService.login(request.email(), request.password());

		return ResponseEntity.ok(ApiResponse.success("Authentication successful", response));
	}

	@GetMapping("/me")
	public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(@AuthenticationPrincipal Jwt jwt) {

		UserResponse response = authService.getUserByEmail(jwt.getSubject());

		return ResponseEntity.ok(ApiResponse.success("User profile retrieved successfully", response));
	}

}
