package com.example.blog.Config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.blog.Utils.ThymeleafDateUtils;

@Configuration
public class ThymeleafUtilsConfig {

    @Bean
    public ThymeleafDateUtils temporals() {
        return new ThymeleafDateUtils();
    }
}
