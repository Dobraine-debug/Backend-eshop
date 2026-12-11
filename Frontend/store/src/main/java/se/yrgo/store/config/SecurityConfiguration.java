package se.yrgo.store.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestClient;
import se.yrgo.store.service.CustomerDetailsService;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfiguration {
    private final RestClient customerClient;

    public SecurityConfiguration(@Value("${customers.url}")String customersUrl){
        this.customerClient = RestClient.builder().baseUrl(customersUrl).build();
    }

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
