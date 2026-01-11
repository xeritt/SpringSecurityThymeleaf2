package ru.javacourse.dbclient.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Value("${server.user.login}")
    String login;

    @Value("${server.user.pass}")
    String pass;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((requests) -> requests
                        //.antMatchers("/", "/home").permitAll()
                        .requestMatchers("/css/**", "/js/**", "/images/**").permitAll() // Permit access to static resources
                        //.requestMatchers("/", "/home").authenticated()
                        //.requestMatchers("/request/test", "/test").authenticated()
                        .anyRequest().authenticated()
                )
                .formLogin((form) -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        //.defaultSuccessUrl("/mfc_count_consservice_form", true)
                        .permitAll()
                )
                .httpBasic(withDefaults())
                .logout(LogoutConfigurer::permitAll);

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {


        UserDetails user =
                User.withDefaultPasswordEncoder()
                        .username(login)
                        .password(pass)
                        .roles("USER")
                        .build();

        return new InMemoryUserDetailsManager(user);
    }
}

