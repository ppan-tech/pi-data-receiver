package com.dshades.services.config;

import com.dshades.services.api.DataReceiverService;

import org.apache.cxf.endpoint.Server;
import org.apache.cxf.jaxrs.JAXRSServerFactoryBean;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider;
import org.apache.cxf.Bus;
import java.util.Arrays;

@Configuration
public class AppConfig {

    @Bean
    public Server rsServer(Bus bus, DataReceiverService dataReceiverService) {
        JAXRSServerFactoryBean endpoint = new JAXRSServerFactoryBean();
        endpoint.setBus(bus);
        endpoint.setServiceBeans(Arrays.asList(dataReceiverService));
        endpoint.setAddress("/");
        endpoint.setProvider(new JacksonJsonProvider());
        return endpoint.create();
    }
}