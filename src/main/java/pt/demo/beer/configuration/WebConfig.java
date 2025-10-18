package pt.demo.beer.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web configuration class responsible for setting up global CORS (Cross-Origin Resource Sharing) settings.
 * <p>
 * This configuration allows the front-end application running on {@code http://localhost:4200}
 * (typically an Angular development server) to communicate with this Spring Boot back-end.
 * <p>
 * The allowed HTTP methods are {@code GET}, {@code POST}, and {@code DELETE}.
 */
@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:4200")
                        .allowedMethods("GET", "POST", "DELETE");
            }
        };
    }
}
