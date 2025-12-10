package com.Mobile.GYM_connect;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.Mobile.GYM_connect.Config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class GymConnectApplication {

	public static void main(String[] args) {
		SpringApplication.run(GymConnectApplication.class, args);
	}

}
