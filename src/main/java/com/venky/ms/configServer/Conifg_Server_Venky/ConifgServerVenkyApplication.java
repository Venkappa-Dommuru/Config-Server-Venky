package com.venky.ms.configServer.Conifg_Server_Venky;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
class ConfigServerVenkyApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigServerVenkyApplication.class, args);
	}

}
