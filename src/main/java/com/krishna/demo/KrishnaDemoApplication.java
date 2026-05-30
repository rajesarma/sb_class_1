package com.krishna.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//@ComponentScan
//@ComponentScan(
//    basePackages = {"com.krishna.demo", "test"}
//    basePackageClasses = {
//        com.krishna.demo.service.EmployeeServiceImpl.class,
//        test.TestOutsideClass.class
//    },
//)
public class KrishnaDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(KrishnaDemoApplication.class, args);
	}

}
