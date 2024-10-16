package com.corelate.accounts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AccountsManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsManagementApplication.class, args);
	}

}
