package com.java.lingvo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.quartz.QuartzAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(exclude = {
        QuartzAutoConfiguration.class
})
@EnableFeignClients
public class LingvoApplication {

    public static void main(String[] args) {
        SpringApplication.run(LingvoApplication.class, args);
    }

}
