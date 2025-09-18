package com.practice.eazyBank.eazyBankApplication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class EazyBankSecurityConfig {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((requests) -> requests
                .requestMatchers("/myAccount" , "/myBalance" , "/myLoans", "/myCards").authenticated()
                .requestMatchers("/notices" , "contact" , "/error").permitAll());
        http.formLogin(withDefaults());
        http.httpBasic(withDefaults());
        return http.build();
    }

//    @Bean
//    public UserDetailsService userDetailService(){
//
//        UserDetails user = User.withUsername("user").password("{noop}54321").authorities("read").build();
//        UserDetails admin = User.withUsername("admin")
//                .password("{bcrypt}$2a$12$wiXDEb4m5sdVbGrkVsuiUehNTXVJOjRDb1ZP7ddYl41eC/zg2sW9O").authorities("admin").build();
//
//        return new InMemoryUserDetailsManager(user , admin);
//    }

    @Bean
    public UserDetailsService userDetailService(DataSource dataSource){

        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public PasswordEncoder passwordEncoder(){

        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

//    @Bean
//    public CompromisedPasswordChecker compromisedPasswordChecker(){
//
//        return new HaveIBeenPwnedRestApiPasswordChecker();
//    }
}



