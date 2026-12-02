package enterprise.sharma.prateek.secureflow.auth.service;

import enterprise.sharma.prateek.secureflow.auth.dto.AuthResponse;
import enterprise.sharma.prateek.secureflow.auth.dto.RegisterRequest;
import enterprise.sharma.prateek.secureflow.auth.dto.UserResponse;

public interface AuthService {

	UserResponse register(RegisterRequest request);

	AuthResponse login(String email, String password);

	UserResponse getUserByEmail(String email);

}
