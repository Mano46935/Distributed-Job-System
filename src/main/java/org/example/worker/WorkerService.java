package org.example.worker;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.example.model.Job;
import org.example.model.JobStatus;
import org.example.queue.JobQueue;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//Place where the actual process takes place.
@Component
public class WorkerService {
    ExecutorService executor= Executors.newFixedThreadPool(3);
private JobQueue jobQueue;
public WorkerService(JobQueue jobQueue){
    this.jobQueue=jobQueue;
}
    @PostConstruct
    public void startWorkers(){

        executor.submit(new JobWorker(jobQueue,this));
        executor.submit(new JobWorker(jobQueue,this));
        executor.submit(new JobWorker(jobQueue,this));

    }
    public void processJob(Job job){
        job.setStatus(JobStatus.PROCESSING);
        try{
        Thread.sleep(15000);}
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        job.setFinishedAt(LocalDateTime.now());
        job.setStatus(JobStatus.COMPLETED);


    }
    @PreDestroy
    public void shutdown(){
        executor.shutdown();
    }

}
