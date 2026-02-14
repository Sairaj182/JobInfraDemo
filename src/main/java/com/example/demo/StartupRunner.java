package com.example.demo;

import com.sairaj.jobinfra.service.JobService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final JobService jobService;

    public StartupRunner(JobService jobService) {
        this.jobService = jobService;
    }

    @Override
    public void run(String... args) {
        jobService.submit("demo.task", "Hello Plugin Infra");
    }
}
