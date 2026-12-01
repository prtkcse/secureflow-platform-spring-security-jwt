package enterprise.sharma.prateek.secureflow.auth.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record UserResponse(

		UUID userId,

		String firstName,

		String lastName,

		String email,

		List<String> roles,

		Instant createdAt

) {

}
