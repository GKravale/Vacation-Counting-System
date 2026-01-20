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

        http.authorizeHttpRequests(auth -> auth.requestMatchers("/").hasAnyAuthority("ADMIN", "USER", "USER_ACCEPT")
                .requestMatchers("/department/CRUD/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/department/CRUD/all/**").hasAuthority("ADMIN")
                .requestMatchers("/department/CRUD/create").hasAuthority("ADMIN")
                .requestMatchers("/department/CRUD/update/**").hasAuthority("ADMIN")
                .requestMatchers("/department/CRUD/delete/**").hasAuthority("ADMIN")

                .requestMatchers("/employee/CRUD/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/employee/CRUD/all/**").hasAuthority("ADMIN")
                .requestMatchers("/employee/CRUD/create").hasAuthority("ADMIN")
                .requestMatchers("/employee/CRUD/update/**").hasAuthority("ADMIN")
                .requestMatchers("/employee/CRUD/delete/**").hasAuthority("ADMIN")

                .requestMatchers("/project/CRUD/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/CRUD/all/**").hasAuthority("ADMIN")
                .requestMatchers("/project/CRUD/create").hasAuthority("ADMIN")
                .requestMatchers("/project/CRUD/update/**").hasAuthority("ADMIN")
                .requestMatchers("/project/CRUD/delete/**").hasAuthority("ADMIN")

                .requestMatchers("/projectEmployee/CRUD/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/projectEmployee/CRUD/all/**").hasAuthority("ADMIN")
                .requestMatchers("/projectEmployee/CRUD/create").hasAuthority("ADMIN")
                .requestMatchers("/projectEmployee/CRUD/update/**").hasAuthority("ADMIN")
                .requestMatchers("/projectEmployee/CRUD/delete/**").hasAuthority("ADMIN")

                .requestMatchers("/scienceBase/CRUD/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/scienceBase/CRUD/all/**").hasAuthority("ADMIN")
                .requestMatchers("/scienceBase/CRUD/create").hasAuthority("ADMIN")
                .requestMatchers("/scienceBase/CRUD/update/**").hasAuthority("ADMIN")
                .requestMatchers("/scienceBase/CRUD/delete/**").hasAuthority("ADMIN")

                .requestMatchers("/scienceBaseElection/CRUD/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/scienceBaseElection/CRUD/all/**").hasAuthority("ADMIN")
                .requestMatchers("/scienceBaseElection/CRUD/create").hasAuthority("ADMIN")
                .requestMatchers("/scienceBaseElection/CRUD/update/**").hasAuthority("ADMIN")
                .requestMatchers("/scienceBaseElection/CRUD/delete/**").hasAuthority("ADMIN")

                .requestMatchers("/structuralUnit/CRUD/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/structuralUnit/CRUD/all/**").hasAuthority("ADMIN")
                .requestMatchers("/structuralUnit/CRUD/create").hasAuthority("ADMIN")
                .requestMatchers("/structuralUnit/CRUD/update/**").hasAuthority("ADMIN")
                .requestMatchers("/structuralUnit/CRUD/delete/**").hasAuthority("ADMIN")

                .requestMatchers("/application/approval/show/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/approval/show/all/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/approval/remove/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/approval/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/approval/update/**").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/application/show/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/show/all/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/remove/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/create").hasAuthority("ADMIN")
                .requestMatchers("/application/update/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/info/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/application/pending/**").hasAnyAuthority( "ADMIN", "USER_ACCEPT")
                .requestMatchers("/application/info/create/confirm").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/project/calculation/show/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/calculation/show/all/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/calculation/remove/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/calculation/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/calculation/update/**   ").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/project/order/show/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/order/show/all/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/order/remove/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/order/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/project/order/update/**").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/sciencebase/application/approval/show/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/application/approval/show/all/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/application/approval/remove/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/application/approval/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/application/approval/update/**").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/sciencebase/calculation/show/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/calculation/show/all/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/calculation/remove/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/calculation/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/calculation/update/**").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/sciencebase/order/show/all").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/order/show/all/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/order/remove/**").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/order/create").hasAnyAuthority("USER", "ADMIN")
                .requestMatchers("/sciencebase/order/update/**").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/employee/filter/**").hasAnyAuthority("USER", "ADMIN")

                .requestMatchers("/admin/calendarday/show/all").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/show/all/**").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/remove/**").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/create").hasAuthority("ADMIN")
                .requestMatchers("/admin/calendarday/update/**").hasAuthority("ADMIN")
                .requestMatchers("/style.css").permitAll()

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