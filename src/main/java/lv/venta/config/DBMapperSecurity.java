package lv.venta.config;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.ldap.userdetails.UserDetailsContextMapper;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import lv.venta.model.Employee;
import lv.venta.model.MyAuthority;
import lv.venta.model.MyUser;
import lv.venta.repo.IEmployeeRepo;
import lv.venta.repo.IMyAuthorityRepo;
import lv.venta.repo.IMyUserRepo;

@Component
public class DBMapperSecurity implements UserDetailsContextMapper {

	private final IMyAuthorityRepo authRepo;
	private final IMyUserRepo userRepo;
	private final IEmployeeRepo employeeRepo;

	public DBMapperSecurity(IMyAuthorityRepo authRepo, IMyUserRepo userRepo, IEmployeeRepo employeeRepo) {
		this.authRepo = authRepo;
		this.userRepo = userRepo;
		this.employeeRepo = employeeRepo;
	}

	@Override
	@Transactional
	public UserDetails mapUserFromContext(org.springframework.ldap.core.DirContextOperations ctx, String username,
			Collection<? extends GrantedAuthority> authorities) {

		MyUser user = userRepo.findByUsername(username);
		System.out.println(user);
		if (user == null) {
			user = new MyUser();
			user.setUsername(username);

			List<MyAuthority> userAuthorities = authRepo.findByTitle("USER");
			MyAuthority defaultAuthority;
			if (userAuthorities.isEmpty()) {
				defaultAuthority = new MyAuthority("USER");
				authRepo.save(defaultAuthority);
			} else {
				defaultAuthority = userAuthorities.get(0);
			}

			user.setAuthority(defaultAuthority);

			Employee employee = createEmployeeFromUsername(username);
			employee = employeeRepo.save(employee);

			user.setEmployee(employee);
			user = userRepo.save(user);
		} else {
			System.out.println(user.getEmployee());
			if (user.getEmployee() == null) {
				Employee employee = createEmployeeFromUsername(username);
				employee = employeeRepo.save(employee);
				user.setEmployee(employee);
				userRepo.save(user);
			}
		}

		SimpleGrantedAuthority auth = new SimpleGrantedAuthority(user.getAuthority().getTitle());
		return new User(user.getUsername(), "", Collections.singletonList(auth));
	}

	private Employee createEmployeeFromUsername(String username) {
		Employee employee = new Employee();

		if (username != null && username.contains(".")) {
			String[] parts = username.split("\\.", 2);
			String firstName = capitalize(parts[0]);
			String lastName = capitalize(parts[1]);

			if (firstName.length() >= 3 && lastName.length() >= 3) {
				employee.setName(firstName);
				employee.setSurname(lastName);
				employee.setNeedsProfileUpdate(true);
			} else {
				employee.setName("TestaVards");
				employee.setSurname("TestaUzvards");
				employee.setNeedsProfileUpdate(true);
			}
		} else {
			employee.setName("TestaVards");
			employee.setSurname("TestaUzvards");
			employee.setNeedsProfileUpdate(true);
		}

		employee.setDepartment(null);
		return employee;
	}

	private String capitalize(String str) {
		if (str == null || str.isEmpty())
			return str;
		return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
	}

	@Override
	public void mapUserToContext(UserDetails user, org.springframework.ldap.core.DirContextAdapter ctx) {
		throw new UnsupportedOperationException();
	}
}
