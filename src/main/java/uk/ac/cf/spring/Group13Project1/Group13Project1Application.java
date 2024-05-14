package uk.ac.cf.spring.Group13Project1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Group13Project1Application {

	public static void main(String[] args) {
		SpringApplication.run(Group13Project1Application.class, args);
	}

}
