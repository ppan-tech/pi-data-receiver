package com.dshades.services;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.boot.builder.SpringApplicationBuilder;

@ComponentScan(basePackages = {
        "com.dshades.services.impl",    // Scan the implementations
        "com.dshades.services.config",  // Scan the AppConfig
        "com.dshades.services.api",     // Scan the Api interfaces
        "com.dshades.services"         // Scan the app itself
})
/*
@SpringBootApplication(scanBasePackages = "com.dshades.services")
public class DataReceiverApplication {
    public static void main(String[] args) {
        ///SpringApplication.run(DataReceiverApplication.class, args);
        ///

        var context = SpringApplication.run(DataReceiverApplication.class, args);
        // Print all bean names to console to see if your service is there
        System.out.println("Checking for DataReceiverService...");
        String[] beans = context.getBeanNamesForType(com.dshades.services.api.DataReceiverService.class);
        for (String bean : beans) {
            System.out.println("pnp:Found bean: " + bean);
        }
    }
}*/

@SpringBootApplication
public class DataReceiverApplication extends SpringBootServletInitializer {

    // This method is required for external Tomcat deployment
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(DataReceiverApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(DataReceiverApplication.class, args);
    }
}