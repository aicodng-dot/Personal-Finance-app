package com.school.sms.desktop;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.school.sms")
@EntityScan(basePackages = "com.school.sms.core.entity")
@EnableJpaRepositories(basePackages = "com.school.sms.core.repository")
public class SmsDesktopApplicationBootstrapper {
}
