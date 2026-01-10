package lv.venta.config;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.ldap.core.DirContextAdapter;
import org.springframework.ldap.core.DirContextOperations;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.ldap.userdetails.UserDetailsContextMapper;
import org.springframework.stereotype.Component;

import lv.venta.model.MyAuthority;
import lv.venta.repo.IMyAuthorityRepo;

@Component
public class DBMapperSecurity implements UserDetailsContextMapper {

	private final IMyAuthorityRepo repo;

	public DBMapperSecurity(IMyAuthorityRepo repo) {
		this.repo = repo;
	}

	@Override
	public UserDetails mapUserFromContext(DirContextOperations ctx, String username,
			Collection<? extends GrantedAuthority> authorities) {

		List<MyAuthority> roles = repo.findByUsersUsername(username);

		if (roles.isEmpty()) {
			return new User(username, "", Collections.singletonList(new SimpleGrantedAuthority("USER")));
		}

		List<SimpleGrantedAuthority> mapped = roles.stream().map(role -> new SimpleGrantedAuthority(role.getTitle()))
				.toList();

		return new User(username, "", mapped);
	}

	@Override
	public void mapUserToContext(UserDetails user, DirContextAdapter ctx) {
		throw new UnsupportedOperationException();
	}
}