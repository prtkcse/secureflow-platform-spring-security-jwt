package enterprise.sharma.prateek.secureflow.auth.config;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

@Configuration
public class JwtConfig {

	@Value("${security.jwt.private-key-path}")
	private String privateKeyPath;

	@Value("${security.jwt.public-key-path}")
	private String publicKeyPath;

	@Value("${security.jwt.issuer}")
	private String issuer;

	@Bean
	public RSAPrivateKey rsaPrivateKey() throws Exception {

		String pem = Files.readString(Path.of(privateKeyPath));

		String content = pem.replace("-----BEGIN PRIVATE KEY-----", "").replace("-----END PRIVATE KEY-----", "")
				.replaceAll("\\s", "");

		byte[] keyBytes = Base64.getDecoder().decode(content);

		PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);

		KeyFactory keyFactory = KeyFactory.getInstance("RSA");

		return (RSAPrivateKey) keyFactory.generatePrivate(keySpec);
	}

	@Bean
	public RSAPublicKey rsaPublicKey() throws Exception {

		String pem = Files.readString(Path.of(publicKeyPath));

		String content = pem.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "")
				.replaceAll("\\s", "");

		byte[] keyBytes = Base64.getDecoder().decode(content);

		X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);

		KeyFactory keyFactory = KeyFactory.getInstance("RSA");

		return (RSAPublicKey) keyFactory.generatePublic(keySpec);
	}

	@Bean
	public RSAKey rsaKey(RSAPrivateKey privateKey, RSAPublicKey publicKey) {

		return new RSAKey.Builder(publicKey).privateKey(privateKey).keyID("secureflow-key-1").build();
	}

	@Bean
	public JWKSource<SecurityContext> jwkSource(RSAKey rsaKey) {

		JWKSet jwkSet = new JWKSet(rsaKey);

		return new ImmutableJWKSet<>(jwkSet);
	}

	@Bean
	public JwtEncoder jwtEncoder(JWKSource<SecurityContext> jwkSource) {

		return new NimbusJwtEncoder(jwkSource);
	}

	@Bean
	public JwtDecoder jwtDecoder(RSAPublicKey publicKey) {

		NimbusJwtDecoder decoder = NimbusJwtDecoder.withPublicKey(publicKey).build();

		decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(issuer));

		return decoder;
	}

}
