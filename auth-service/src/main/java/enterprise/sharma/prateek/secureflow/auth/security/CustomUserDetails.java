package enterprise.sharma.prateek.secureflow.auth.security;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import enterprise.sharma.prateek.secureflow.auth.entity.User;

public class CustomUserDetails implements UserDetails {

	private final UUID userId;

	private final String email;

	private final String password;

	private final boolean enabled;

	private final boolean accountLocked;

	private final List<GrantedAuthority> authorities;

	public CustomUserDetails(User user) {

		this.userId = user.getId();

		this.email = user.getEmail();

		this.password = user.getPassword();

		this.enabled = user.isEnabled();

		this.accountLocked = user.isAccountLocked();

		this.authorities = user.getRoles().stream()
				.map(role -> (GrantedAuthority) new SimpleGrantedAuthority("ROLE_" + role.getName().name())).toList();
	}

	public UUID getUserId() {
		return userId;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public @Nullable String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return email;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return !accountLocked;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return enabled;
	}

}
