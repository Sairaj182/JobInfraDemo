package com.example.demo.executor;

import com.sairaj.jobinfra.executor.JobExecutor;
import com.sairaj.jobinfra.core.Job;
import org.springframework.stereotype.Component;

@Component
public class DemoExecutor implements JobExecutor {

    @Override
    public String getHandlerName() {
        return "demo.task";
    }

    @Override
    public void execute(Job job) throws Exception{
        // if(1==1) throw new Exception("Failed..");
        Thread.sleep(1000);
        System.out.println("1s DemoExecutor executed -> thread: " + Thread.currentThread().getName() + "; "+job.getPayload());
    }
}
