package lv.venta.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lv.venta.service.impl.MyUserDetailsManagerServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Bean
	public MyUserDetailsManagerServiceImpl loadMyUserDetailsManager() {
		return new MyUserDetailsManagerServiceImpl();
	}

	@Bean
	public DaoAuthenticationProvider loadDaoAuthProvider() {
		PasswordEncoder passEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
		MyUserDetailsManagerServiceImpl service = loadMyUserDetailsManager();

		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setPasswordEncoder(passEncoder);
		provider.setUserDetailsService(service);

		return provider;

	}

	@Bean
	public SecurityFilterChain configureUrlsSecurity(HttpSecurity http) throws Exception {

		http.authorizeHttpRequests(auth -> auth
				.requestMatchers("/department/CRUD/all").hasAnyAuthority("USER", "ADMIN")
				.requestMatchers("/department/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/department/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/department/CRUD/delete/**").hasAuthority("ADMIN")
				
				.requestMatchers("/employee/CRUD/all").hasAnyAuthority("USER", "ADMIN")
				.requestMatchers("/employee/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/employee/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/employee/CRUD/delete/**").hasAuthority("ADMIN")
				
				
				.requestMatchers("/project/CRUD/all").hasAnyAuthority("USER", "ADMIN")
				.requestMatchers("/project/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/project/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/project/CRUD/delete/**").hasAuthority("ADMIN")
				
				
				.requestMatchers("/projectEmployee/CRUD/all").hasAnyAuthority("USER", "ADMIN")
				.requestMatchers("/projectEmployee/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/projectEmployee/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/projectEmployee/CRUD/delete/**").hasAuthority("ADMIN")
				
				.requestMatchers("/scienceBase/CRUD/all").hasAnyAuthority("USER", "ADMIN")
				.requestMatchers("/scienceBase/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBase/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBase/CRUD/delete/**").hasAuthority("ADMIN")
				
				.requestMatchers("/scienceBaseElection/CRUD/all").hasAnyAuthority("USER", "ADMIN")
				.requestMatchers("/scienceBaseElection/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBaseElection/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBaseElection/CRUD/delete/**").hasAuthority("ADMIN")
				
				.requestMatchers("/structuralUnit/CRUD/all").hasAnyAuthority("USER", "ADMIN")
				.requestMatchers("/structuralUnit/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/structuralUnit/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/structuralUnit/CRUD/delete/**").hasAuthority("ADMIN")
				
				.requestMatchers("/application/approval/**").hasAnyAuthority("USER", "ADMIN")
				
				.requestMatchers("/application/**").hasAnyAuthority("USER", "ADMIN")
				
				.requestMatchers("/project/calculation/**").hasAnyAuthority("USER", "ADMIN")
				
				.requestMatchers("/project/order/**").hasAnyAuthority("USER", "ADMIN")
				
				.requestMatchers("/sciencebase/application/approval/**").hasAnyAuthority("USER", "ADMIN")
				
				.requestMatchers("/sciencebase/calculation/**").hasAnyAuthority("USER", "ADMIN")
				
				.requestMatchers("/sciencebase/order/**").hasAnyAuthority("USER", "ADMIN")
				);

		http.formLogin(auth -> auth.permitAll());

		http.csrf(auth -> auth.disable());

		return http.build();

	}

}