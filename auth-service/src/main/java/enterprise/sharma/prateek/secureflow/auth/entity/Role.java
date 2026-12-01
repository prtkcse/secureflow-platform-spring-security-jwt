package enterprise.sharma.prateek.secureflow.auth.entity;

import enterprise.sharma.prateek.secureflow.auth.enums.RoleName;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "roles")
public class Role {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, unique = true, length = 50)
	private RoleName name;

	@Column(length = 255)
	private String description;

	protected Role() {
	}

	public Long getId() {
		return id;
	}

	public RoleName getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

}
