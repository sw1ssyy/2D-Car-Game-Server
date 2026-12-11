package com.sw1ssyy.timeattack;

import org.springframework.boot.SpringApplication;

public class TestTimeattackApplication {

	public static void main(String[] args) {
		SpringApplication.from(TimeattackApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
