package se.yrgo.store.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/store/profile/customer-info").authenticated()
                        .requestMatchers("/store/profile/order-status").authenticated()
                        .requestMatchers("/store/profile/order-history").authenticated()
                        .requestMatchers("/store/cart").authenticated()
                        .anyRequest().permitAll())
                .formLogin(form -> form.defaultSuccessUrl("/store/profile/customer-info"))
                .formLogin(withDefaults())
                .logout(logout -> logout
                        .logoutSuccessUrl("/store")
                        .invalidateHttpSession(true)
                        .permitAll())
                .httpBasic(withDefaults());
        http.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"));
        http.headers(headers -> headers
                .frameOptions(frameOptions -> frameOptions.sameOrigin()));

        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
