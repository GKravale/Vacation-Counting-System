package lv.venta.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lv.venta.service.impl.MyUserDetailsManagerServiceImpl;

@Configuration
@EnableMethodSecurity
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
				.requestMatchers("/").hasAnyAuthority("ADMIN", "USER", "USER_ACCEPT", "USER_FILTER")
				
				.requestMatchers("/my/**").hasAnyAuthority("USER", "ADMIN", "USER_ACCEPT", "USER_FILTER")
				
				.requestMatchers("/department/CRUD/all").hasAuthority("ADMIN")
				.requestMatchers("/department/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/department/CRUD/create").hasAuthority("ADMIN")
				.requestMatchers("/department/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/department/CRUD/delete/**").hasAuthority("ADMIN")

				.requestMatchers("/employee/CRUD/all").hasAuthority("ADMIN")
				.requestMatchers("/employee/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/employee/CRUD/create").hasAuthority("ADMIN")
				.requestMatchers("/employee/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/employee/CRUD/delete/**").hasAuthority("ADMIN")

				.requestMatchers("/project/CRUD/all").hasAuthority("ADMIN")
				.requestMatchers("/project/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/project/CRUD/create").hasAuthority("ADMIN")
				.requestMatchers("/project/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/project/CRUD/delete/**").hasAuthority("ADMIN")

				.requestMatchers("/projectEmployee/CRUD/all").hasAuthority("ADMIN")
				.requestMatchers("/projectEmployee/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/projectEmployee/CRUD/create").hasAuthority("ADMIN")
				.requestMatchers("/projectEmployee/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/projectEmployee/CRUD/delete/**").hasAuthority("ADMIN")

				.requestMatchers("/scienceBase/CRUD/all").hasAuthority("ADMIN")
				.requestMatchers("/scienceBase/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBase/CRUD/create").hasAuthority("ADMIN")
				.requestMatchers("/scienceBase/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBase/CRUD/delete/**").hasAuthority("ADMIN")

				.requestMatchers("/scienceBaseElection/CRUD/all").hasAuthority("ADMIN")
				.requestMatchers("/scienceBaseElection/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBaseElection/CRUD/create").hasAuthority("ADMIN")
				.requestMatchers("/scienceBaseElection/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/scienceBaseElection/CRUD/delete/**").hasAuthority("ADMIN")

				.requestMatchers("/structuralUnit/CRUD/all").hasAuthority("ADMIN")
				.requestMatchers("/structuralUnit/CRUD/all/**").hasAuthority("ADMIN")
				.requestMatchers("/structuralUnit/CRUD/create").hasAuthority("ADMIN")
				.requestMatchers("/structuralUnit/CRUD/update/**").hasAuthority("ADMIN")
				.requestMatchers("/structuralUnit/CRUD/delete/**").hasAuthority("ADMIN")

				.requestMatchers("/application/approval/show/all").hasAnyAuthority("ADMIN", "USER_ACCEPT")
				.requestMatchers("/application/approval/show/all/**").hasAuthority("ADMIN")
				.requestMatchers("/application/approval/remove/**").hasAuthority("ADMIN")
				.requestMatchers("/application/approval/create").hasAuthority("ADMIN")
				.requestMatchers("/application/approval/update/**").hasAuthority("ADMIN")

				.requestMatchers("/application/show/all").hasAuthority("ADMIN")
				.requestMatchers("/application/show/all/**").hasAuthority("ADMIN")
				.requestMatchers("/application/remove/**").hasAuthority("ADMIN")
				.requestMatchers("/application/create").hasAuthority("ADMIN")
				.requestMatchers("/application/update/**").hasAuthority("ADMIN")
                .requestMatchers("/application/info/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/info/create/confirm").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/project/calculation/show/all").hasAuthority("ADMIN")
				.requestMatchers("/project/calculation/show/all/**").hasAuthority("ADMIN")
				.requestMatchers("/project/calculation/remove/**").hasAuthority("ADMIN")
				.requestMatchers("/project/calculation/create").hasAuthority("ADMIN")
				.requestMatchers("/project/calculation/update/**").hasAuthority("ADMIN")

				.requestMatchers("/project/order/show/all").hasAuthority("ADMIN")
				.requestMatchers("/project/order/show/all/**").hasAuthority("ADMIN")
				.requestMatchers("/project/order/remove/**").hasAuthority("ADMIN")
				.requestMatchers("/project/order/create").hasAuthority("ADMIN")
				.requestMatchers("/project/order/update/**").hasAuthority("ADMIN")

				.requestMatchers("/sciencebase/application/approval/show/all").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/application/approval/show/all/**").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/application/approval/remove/**").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/application/approval/create").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/application/approval/update/**").hasAuthority("ADMIN")

				.requestMatchers("/sciencebase/calculation/show/all").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/calculation/show/all/**").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/calculation/remove/**").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/calculation/create").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/calculation/update/**").hasAuthority("ADMIN")

				.requestMatchers("/sciencebase/order/show/all").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/order/show/all/**").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/order/remove/**").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/order/create").hasAuthority("ADMIN")
				.requestMatchers("/sciencebase/order/update/**").hasAuthority("ADMIN")

				.requestMatchers("/employee/filter/**").hasAnyAuthority("USER_FILTER", "ADMIN")

				.requestMatchers("/application/pending/**").hasAnyAuthority("USER_ACCEPT", "ADMIN")

                .requestMatchers("/admin/calendarday/show/all").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/show/all/**").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/remove/**").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/create").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/update/**").hasAuthority("ADMIN")
				
				/*.requestMatchers("/email").hasAnyAuthority("USER_ACCEPT", "ADMIN")
				.requestMatchers("/email/send").hasAnyAuthority("USER_ACCEPT", "ADMIN")
				
				.requestMatchers("/create/docx").hasAnyAuthority("USER_ACCEPT", "ADMIN")*/
				);

        http.formLogin(auth -> auth.permitAll());

        http.csrf(auth -> auth.disable());

		http.formLogin(auth -> auth.defaultSuccessUrl("/my/profile", true));

		return http.build();

    }

}