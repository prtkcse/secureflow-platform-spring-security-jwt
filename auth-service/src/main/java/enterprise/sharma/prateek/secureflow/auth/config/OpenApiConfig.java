package enterprise.sharma.prateek.secureflow.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI authServiceOpenApi() {

		return new OpenAPI().info(new Info().title("SecureFlow Auth Service API")
				.description("Authentication and identity APIs " + "for SecureFlow Platform").version("1.0.0")
				.contact(new Contact().name("SecureFlow")
						.url("https://github.com/prtkcse/secureflow-platform-spring-security-jwt")));
	}

}
