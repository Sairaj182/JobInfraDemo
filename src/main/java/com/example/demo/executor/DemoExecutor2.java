package com.example.demo.executor;

import com.sairaj.jobinfra.executor.JobExecutor;
import com.sairaj.jobinfra.core.Job;
import org.springframework.stereotype.Component;


@Component
public class DemoExecutor2 implements JobExecutor {

    @Override
    public String getHandlerName() {
        return "demo2.task";
    }

    @Override
    public void execute(Job job) {
        try {
            int min = 1000;
            int max = 5000;
            int taskTime = (int)(Math.random() * ((max - min) + 1)) + min;
            Thread.sleep(taskTime);
            System.out.println(taskTime/1000 + "s DemoExecutor2 executed -> thread: " + Thread.currentThread().getName() + "; "+job.getPayload());
        } catch (InterruptedException ignored) {}
    }
}
