package com.blooddonation.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync

public class AppConfig {
    // Async executor and MongoDB auditing enabled via annotations
}
