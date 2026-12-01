package enterprise.sharma.prateek.secureflow.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

	@Bean
	public RouteLocator secureFlowRoutes(RouteLocatorBuilder builder) {

		return builder.routes()

				// Authentication Service
				.route("auth-service", route -> route.path("/api/auth/**").uri("lb://AUTH-SERVICE"))

				// Employee Service
				.route("employee-service", route -> route.path("/api/employees/**").uri("lb://EMPLOYEE-SERVICE"))

				// Access Management Service
				.route("access-service", route -> route.path("/api/access-requests/**").uri("lb://ACCESS-SERVICE"))

				// Audit Service
				.route("audit-service", route -> route.path("/api/audit/**").uri("lb://AUDIT-SERVICE"))

				.build();
	}

}
