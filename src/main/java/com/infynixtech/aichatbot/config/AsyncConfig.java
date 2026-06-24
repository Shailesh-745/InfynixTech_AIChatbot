package com.infynixtech.aichatbot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

/**
 * Configuration class to enable and configure asynchronous processing (Multithreading) in Spring Boot.
 * Demonstrates the Concurrency requirement.
 */
@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "chatbotTaskExecutor")
    public Executor chatbotTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // Set core pool size (minimum number of threads to keep in the pool)
        executor.setCorePoolSize(4);
        // Set maximum pool size
        executor.setMaxPoolSize(10);
        // Set queue capacity for holding tasks before they are executed
        executor.setQueueCapacity(50);
        // Thread prefix name for debugging logs
        executor.setThreadNamePrefix("ChatBot-Thread-");
        // Initialize the executor
        executor.initialize();
        return executor;
    }
}
