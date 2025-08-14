package ru.oorzhak.uruqhai;

import org.springframework.boot.SpringApplication;

public class TestUruqhaiApplication {

	public static void main(String[] args) {
		SpringApplication.from(UruqhaiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
