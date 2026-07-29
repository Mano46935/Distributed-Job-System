package org.example.worker;

import org.example.messaging.JobPublisher;
import org.example.model.Job;
//import org.example.queue.JobQueue;
import org.example.service.JobService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Component

public class WorkerCheck {
WorkerService workerService;
//JobQueue jobQueue;
JobService service;
private JobPublisher jobPublisher;
WorkerCheck(JobService service,WorkerService workerService,JobPublisher jobPublisher){

//    this.jobQueue=jobQueue;
    this.service=service;
    this.workerService=workerService;
    this.jobPublisher=jobPublisher;
}
@Scheduled(fixedRate =5000)
public void workerCheck(){
    for(WorkerState workerState:workerService.getStates()){
        if(workerState.getHeartbeat()!=null) {
            Duration duration = Duration.between(workerState.getHeartbeat(), Instant.now());
//            System.out.println(duration+" "+workerState.getWorkerId());
//            System.out.println("Checking worker " + workerState.getWorkerId());

            System.out.println("Heartbeat = " + workerState.getHeartbeat());

            System.out.println("Current Job = " + workerState.getCurrentJobId());



            System.out.println("Seconds since heartbeat = " + duration.getSeconds());
            if (duration.getSeconds() > 15) {
                int currentJobId = workerState.getCurrentJobId();
                workerState.setStatus(WorkerStatus.DEAD);
                workerState.setCurrentJobId(0);
                workerState.setHeartbeat(null);

                Job job = service.getJob(currentJobId);

                    if(job!=null){
                        System.out.println("Re queue "+job.getName());
//                    jobQueue.enqueue(job);}
                        jobPublisher.publish(job);}


            }
        }
    }
}
}
