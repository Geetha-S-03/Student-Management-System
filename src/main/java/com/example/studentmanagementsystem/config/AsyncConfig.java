package com.example.studentmanagementsystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.ThreadPoolExecutor;
//Custom Executor
@Configuration
public class AsyncConfig {
    @Bean
    //it created the manager object

    public ThreadPoolTaskExecutor taskExecutor(){
        //new manager is created
        ThreadPoolTaskExecutor executor=new ThreadPoolTaskExecutor();
        //now declar how many worker and oreders accept for this new manager

        //maintains two thread
        executor.setCorePoolSize(2);
        //it allow max of 5 thread
        executor.setMaxPoolSize(5);

        //Queue capacity
        executor.setQueueCapacity(10);

        //customize thread name
        executor.setThreadNamePrefix("student-async-");
        executor.setRejectedExecutionHandler(
                new ThreadPoolExecutor.CallerRunsPolicy()
        );
//initilize the executor
        executor.initialize();
        return executor;
    }


}
