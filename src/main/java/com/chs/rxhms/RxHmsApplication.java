package com.chs.rxhms;

import org.chsframework.core.commons.config.EnableChsCommons;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableChsCommons
//@EnableJpaRepositories(basePackages = { "com.chs.rxhms.*.repository" })
//@EntityScan(basePackages = { "com.chs.rxhms.*.entity" })
@SpringBootApplication(scanBasePackages = { "com.chs" })
public class RxHmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(RxHmsApplication.class, args);
	}

}
 