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
        jobService.submit("demo.task", "job1");
        jobService.submit("demo2.task", "job2");
        jobService.submit("demo2.task", "job3");
        jobService.submit("demo2.task", "job4");
        jobService.submit("demo2.task", "job5");
        jobService.submit("demo2.task", "job6");
        jobService.submit("demo2.task", "job7");
        jobService.submit("demo2.task", "job8");
        jobService.submit("demo2.task", "job9");
        jobService.submit("demo2.task", "job10");
        jobService.submit("demo2.task", "job11");
    }
}
