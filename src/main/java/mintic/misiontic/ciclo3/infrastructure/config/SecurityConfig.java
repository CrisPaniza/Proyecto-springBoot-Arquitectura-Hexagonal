package mintic.misiontic.ciclo3.infrastructure.config;

import mintic.misiontic.ciclo3.application.port.out.GetUserByEmailPort;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.domain.valueobject.UserEmail;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import java.util.List;

@Slf4j
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

  private final GetUserByEmailPort getUserByEmailPort;

  @Bean
  public SecurityFilterChain filterChain(final HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(auth -> auth
            // Swagger y API pública
            .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
            // API REST — para Postman/Swagger sin sesión de formulario
            .requestMatchers("/api/**").permitAll()
            // Recursos estáticos
                .requestMatchers("/activar").permitAll()
                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
            // Todo lo demás requiere autenticación
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/login")
            .defaultSuccessUrl("/", true)
            .failureUrl("/login?error")
            .permitAll()
        )
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout")
            .permitAll()
        )
        .csrf(csrf -> csrf
            // Desactivar CSRF para la API REST (no usa cookies de sesión)
            .ignoringRequestMatchers("/api/**")
        );

    return http.build();
  }

  @Bean
  public UserDetailsService userDetailsService() {
    return username -> {
      log.info(">>> Intentando login con username: {}", username);
      try {
        final UserModel user = getUserByEmailPort
                .getByEmail(new UserEmail(username))
                .orElseThrow(() -> new UsernameNotFoundException("No encontrado: " + username));

        log.info(">>> Usuario encontrado: {} | hash: {}", user.getEmail().value(), user.getPassword().value());

        return new org.springframework.security.core.userdetails.User(
                user.getEmail().value(),
                user.getPassword().value(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())));
      } catch (Exception e) {
        log.error(">>> Error COMPLETO en login: ", e);  // <-- agrega el segundo parámetro
        throw new UsernameNotFoundException("Usuario no encontrado: " + username);
      }
    };
  }

  @Bean
  public AuthenticationManager authenticationManager(
          UserDetailsService userDetailsService,
          PasswordEncoder passwordEncoder) throws Exception {
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
    provider.setUserDetailsService(userDetailsService);
    provider.setPasswordEncoder(passwordEncoder);
    return new ProviderManager(provider);
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder(12);
  }
}
