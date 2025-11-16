package com.study.springBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * Main Application Class
 *
 * @SpringBootApplication is a convenience annotation that combines:
 * - @Configuration: Indicates this class contains Spring Bean definitions
 * - @EnableAutoConfiguration: Enables Spring Boot's auto-configuration
 * - @ComponentScan: Scans for components in current package and sub-packages
 */
@SpringBootApplication
public class SpringBootDemoApplication {

	/**
	 * Main method - Entry point of Spring Boot application
	 *
	 * SpringApplication.run() does:
	 * 1. Creates ApplicationContext (IoC Container)
	 * 2. Scans for components (@Component, @Service, @Repository, @Controller)
	 * 3. Auto-configures beans based on classpath
	 * 4. Starts embedded Tomcat server
	 * 5. Deploys the application
	 */
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);

		// Print all registered beans (for learning purposes)
		System.out.println("\n========== APPLICATION CONTEXT BEANS ==========");
		String[] beanNames = context.getBeanDefinitionNames();
		System.out.println("Total Beans: " + beanNames.length);

		// Print only our custom beans
		System.out.println("\n========== CUSTOM BEANS ==========");
		for (String beanName : beanNames) {
			if (beanName.contains("student") || beanName.contains("app")) {
				System.out.println("Bean: " + beanName);
			}
		}
		System.out.println("===============================================\n");
	}
}