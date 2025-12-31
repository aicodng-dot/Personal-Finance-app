package com.school.sms.desktop;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import javafx.application.Application;

@SpringBootApplication
@ComponentScan(basePackages = {"com.school.sms"})
@EntityScan(basePackages = {"com.school.sms.core.entity"})
public class SmsDesktopLauncher {
    public static void main(String[] args) {
        Application.launch(SmsDesktopApplication.class, args);
    }
}
