package myweb.ssm.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.DefaultSecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityFilterChain {

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public DefaultSecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // csrf disable
        http.csrf( (auth) -> auth.disable() );

        // form 로그인 방식 disable
        http.formLogin( (auth) -> auth.disable() );

        // http basic 인증 방식 disable
        http.httpBasic( (auth) -> auth.disable() );

        // 경로별 인가 작업
        http.authorizeHttpRequests( (auth) -> auth
                // 이 경로는 아무나 접근 가능
                .requestMatchers("/auth/login", "/member/signup", "/board/list", "/").permitAll()
                // ADMIN 권한만 접근 가능
                .requestMatchers("/admin").hasRole("ADMIN")
                // 위에 해당하지 않으면 로그인한 사용자만 가능
                .anyRequest().authenticated());

        http.sessionManagement( (session) -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }

}
