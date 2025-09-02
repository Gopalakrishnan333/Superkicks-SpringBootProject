package com.example.Online_Shoe_Store.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfiguration implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/trends-images/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/trends-images/");

        registry.addResourceHandler("/mens-images/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/mens-images/");

        registry.addResourceHandler("/womens-images/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/womens-images/");

        registry.addResourceHandler("/kids-images/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/kids-images/");

    }
}
