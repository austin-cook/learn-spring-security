package pro.austincook.learn_spring_security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import pro.austincook.learn_spring_security.filter.JwtFilter;

@Configuration
@EnableWebSecurity // tells it I am creating a custom flow for security
public class SecurityConfig {
    @Autowired
    private UserDetailsService userDetailsService; // this will inject our CustomUserDetailsService
    @Autowired
    private JwtFilter jwtFilter;

    // specify your security configuration
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(customizer -> customizer.disable()) // disable CSRF
                .authorizeHttpRequests(request -> request
                        .requestMatchers("/register", "/login").permitAll() // "register" and "login" don't use authentication
                        .anyRequest().authenticated()) // any other request should be authenticated
                .httpBasic(Customizer.withDefaults()) // allow login support from API (Postman)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // specify that sessions are stateless
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build(); // must build at end
    }

    /*
    This is a hardcoded user service where there are 2 valid users
     */
//    // Modify how users are stored and interacted with
//    @Bean
//    public UserDetailsService userDetailsService() {
//        // create users
//        UserDetails user1 = User
//                .withDefaultPasswordEncoder()
//                .username("user1")
//                .password("pass1")
//                .roles("USER")
//                .build();
//        UserDetails user2 = User
//                .withDefaultPasswordEncoder()
//                .username("user2")
//                .password("pass2")
//                .roles("ADMIN")
//                .build();
//
//        // register users with user manager
//        return new InMemoryUserDetailsManager(user1, user2);
//    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        provider.setUserDetailsService(userDetailsService); // our CustomUserDetailsService
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
