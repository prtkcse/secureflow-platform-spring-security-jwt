package enterprise.sharma.prateek.secureflow.auth.security;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import enterprise.sharma.prateek.secureflow.auth.entity.User;

@Service
public class JwtService {

	private final JwtEncoder jwtEncoder;

	private final long expirationMinutes;

	private final String issuer;

	public JwtService(JwtEncoder jwtEncoder, @Value("${security.jwt.expiration-minutes}") long expirationMinutes,
			@Value("${security.jwt.issuer}") String issuer) {

		this.jwtEncoder = jwtEncoder;
		this.expirationMinutes = expirationMinutes;
		this.issuer = issuer;
	}

	public String generateAccessToken(User user) {

		Instant now = Instant.now();

		Instant expiresAt = now.plusSeconds(expirationMinutes * 60);

		List<String> roles = user.getRoles().stream().map(role -> role.getName().name()).toList();

		JwtClaimsSet claims = JwtClaimsSet.builder().issuer(issuer).issuedAt(now).expiresAt(expiresAt)
				.subject(user.getEmail()).claim("userId", user.getId().toString()).claim("roles", roles).build();

		JwsHeader header = JwsHeader.with(org.springframework.security.oauth2.jose.jws.SignatureAlgorithm.RS256)
				.keyId("secureflow-key-1").build();

		return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
	}

	public Instant getExpirationTime() {

		return Instant.now().plusSeconds(expirationMinutes * 60);
	}

}
