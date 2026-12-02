package enterprise.sharma.prateek.secureflow.auth.service;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import enterprise.sharma.prateek.secureflow.auth.dto.AuthResponse;
import enterprise.sharma.prateek.secureflow.auth.dto.RegisterRequest;
import enterprise.sharma.prateek.secureflow.auth.dto.UserResponse;
import enterprise.sharma.prateek.secureflow.auth.entity.Role;
import enterprise.sharma.prateek.secureflow.auth.entity.User;
import enterprise.sharma.prateek.secureflow.auth.enums.RoleName;
import enterprise.sharma.prateek.secureflow.auth.repository.RoleRepository;
import enterprise.sharma.prateek.secureflow.auth.repository.UserRepository;
import enterprise.sharma.prateek.secureflow.auth.security.JwtService;
import enterprise.sharma.prateek.secureflow.common.exception.BusinessException;

@Service
public class AuthServiceImpl implements AuthService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AuthServiceImpl.class);

	private static final Logger SECURITY_LOGGER = LoggerFactory.getLogger("SECURITY_LOGGER");

	private static final Logger ERROR_LOGGER = LoggerFactory.getLogger("ERROR_LOGGER");

	private final UserRepository userRepository;

	private final RoleRepository roleRepository;

	private final PasswordEncoder passwordEncoder;

	private final AuthenticationManager authenticationManager;

	private final JwtService jwtService;

	public AuthServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
			PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {

		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}

	@Override
	@Transactional
	public UserResponse register(RegisterRequest request) {

		if (request.password().getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {

			throw new BusinessException("Password must not exceed 72 UTF-8 bytes");
		}
		
		String normalizedEmail = normalizeEmail(request.email());

		if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {

			throw new BusinessException("An account with this email already exists");
		}

		Role employeeRole = roleRepository.findByName(RoleName.EMPLOYEE).orElseThrow(
				() -> new IllegalStateException("EMPLOYEE role not found. " + "Check database migrations."));

		User user = User.create();

		user.setFirstName(request.firstName().trim());
		user.setLastName(request.lastName().trim());
		user.setEmail(normalizedEmail);

		user.setPassword(passwordEncoder.encode(request.password()));

		user.addRole(employeeRole);

		User savedUser = userRepository.save(user);

		LOGGER.info("User registered successfully. userId={}", savedUser.getId());

		SECURITY_LOGGER.info("New user registration. userId={}", savedUser.getId());

		return toUserResponse(savedUser);

	}

	@Override
	@Transactional(readOnly = true)
	public AuthResponse login(String email, String password) {
		String normalizedEmail = normalizeEmail(email);

		try {

			Authentication authentication = authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(normalizedEmail, password));

			User user = userRepository.findByEmailIgnoreCase(normalizedEmail)
					.orElseThrow(() -> new IllegalStateException("Authenticated user not found"));

			String accessToken = jwtService.generateAccessToken(user);

			List<String> roles = user.getRoles().stream().map(role -> role.getName().name()).toList();

			SECURITY_LOGGER.info("Authentication successful. userId={}", user.getId());

			return new AuthResponse(accessToken, "Bearer", jwtService.getExpirationTime(), user.getId(),
					user.getEmail(), roles);

		} catch (AuthenticationException ex) {

			SECURITY_LOGGER.warn("Authentication failed for email={}", normalizedEmail);

			throw ex;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public UserResponse getUserByEmail(String email) {
		User user = userRepository.findByEmailIgnoreCase(normalizeEmail(email))
				.orElseThrow(() -> new BusinessException("User not found"));

		return toUserResponse(user);
	}

	private UserResponse toUserResponse(User user) {

		List<String> roles = user.getRoles().stream().map(role -> role.getName().name()).toList();

		return new UserResponse(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(), roles,
				user.getCreatedAt());
	}

	private String normalizeEmail(String email) {

		return email.trim().toLowerCase(Locale.ROOT);
	}

}
