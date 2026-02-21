package ru.itis.demo.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import ru.itis.demo.exceptions.UserNotFoundException;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/api/**")
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse()
                        )
                )
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/signUp", "/confirm", "/success",  "/api/**", "/static/**").permitAll()
                        .requestMatchers("/user/**").hasRole("USER")
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")  // Página personalizada de login
                        .loginProcessingUrl("/perform_login")  // Endpoint para procesar login
                        .defaultSuccessUrl("/functions", true)  // Redirección después de login
                        .failureUrl("/Login")// URL para errores
                        .failureHandler(new UserNotFoundException())
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/perform_logout")  // Endpoint para logout
                        .logoutSuccessUrl("/login?logout=true")  // Redirección después de logout
                        .deleteCookies("JSESSIONID")  // Eliminar cookie de sesión
                        .invalidateHttpSession(true)  // Invalidar la sesión
                        .permitAll()
                )
                .sessionManagement(session -> session
                        .sessionFixation().changeSessionId()  // Protección contra fijación de sesión
                        .maximumSessions(1)  // Máximo una sesión por usuario
                        .expiredUrl("/signIn?expired=true")  // URL para sesión expirada
                );
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}


