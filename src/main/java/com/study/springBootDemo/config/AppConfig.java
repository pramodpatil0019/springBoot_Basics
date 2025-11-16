package com.study.springBootDemo.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * AppConfig - Application Configuration Class
 *
 * @Configuration: Indicates this class contains @Bean definitions
 * - Spring processes this class at startup
 * - Creates and registers beans in ApplicationContext
 *
 * Purpose:
 * - Define custom beans
 * - Configure application behavior
 * - Override default configurations
 */
@Configuration
public class AppConfig {

    /**
     * @Value: Injects values from application.yml
     * Can use default values: @Value("${app.name:DefaultName}")
     */
    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    /**
     * Bean Definition Example
     *
     * @Bean: Tells Spring to manage this object
     * Method name becomes bean name (unless specified otherwise)
     * Return type is the bean type
     */
    @Bean
    public AppInfo appInfo() {
        System.out.println("Creating AppInfo bean...");
        return new AppInfo(appName, appVersion);
    }

    /**
     * CORS Configuration
     * Allows frontend applications to call this API
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("*")  // Allow all origins (use specific origins in production)
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*")
                        .maxAge(3600);
            }
        };
    }

    /**
     * Inner class for App Information
     * This demonstrates how to create custom beans
     */
    public static class AppInfo {
        private final String name;
        private final String version;

        public AppInfo(String name, String version) {
            this.name = name;
            this.version = version;
        }

        public String getName() {
            return name;
        }

        public String getVersion() {
            return version;
        }

        @Override
        public String toString() {
            return "AppInfo{name='" + name + "', version='" + version + "'}";
        }
    }
}