package fit.se.shippingservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        config.addAllowedOriginPattern("*");   // cho phép mọi origin
        config.addAllowedMethod("*");           // GET, POST, PUT, DELETE, ...
        config.addAllowedHeader("*");           // mọi header
        config.setAllowCredentials(false);      // không cần cookie/auth

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); // áp dụng cho tất cả endpoint

        return new CorsFilter(source);
    }
}