package com.micron.vehicles;

import ch.qos.logback.core.joran.spi.ConsoleTarget;
import com.micron.vehicles.domain.ApplicationUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication

public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context =  SpringApplication.run(Application.class, args);


		JWTService service = context.getBean(JWTService.class);
		ApplicationUser user = new ApplicationUser().builder().login("Luiz").build();
		String token = service.generateToken(user);
		System.out.println(token);
		System.out.println(service.tokenIsValid(token));
		System.out.println(service.getUserLogin(token));
	}

}
