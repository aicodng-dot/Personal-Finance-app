package com.school.sms.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.school.sms")
@EntityScan(basePackages = "com.school.sms.core.entity")
@EnableJpaRepositories(basePackages = "com.school.sms.core.repository")
public class SmsWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmsWebApplication.class, args);
    }
}
