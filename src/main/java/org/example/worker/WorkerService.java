package org.example.worker;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.example.model.Job;
import org.example.model.JobStatus;
import org.example.queue.JobQueue;
import org.example.repository.JobRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//Place where the actual process takes place.
@Component
public class WorkerService {
    ExecutorService executor= Executors.newFixedThreadPool(3);
private JobQueue jobQueue;
private JobRepository repository;
List<WorkerState> workerStates=new ArrayList<>();
public WorkerService(JobQueue jobQueue, JobRepository repository){
    this.jobQueue=jobQueue;
    this.repository=repository;
}public List<WorkerState> getStates(){
    return workerStates;
    }
    @PostConstruct
    public void startWorkers(){
for(int i=0;i<3;i++){
    WorkerState workerState=new WorkerState(i);
    workerState.setStatus(WorkerStatus.IDLE);
    workerStates.add(workerState);
    executor.submit(new JobWorker(jobQueue,this,repository, workerState));
}
//        executor.submit(new JobWorker(jobQueue,this,repository));
//        executor.submit(new JobWorker(jobQueue,this,repository));
//        executor.submit(new JobWorker(jobQueue,this,repository));

    }
    public void processJob(Job job,WorkerState workerState){
        job.setStatus(JobStatus.PROCESSING);
        repository.save(job);
    if(job.getName().equals("Kill")){
        job.setName("HelloTest");
        repository.save(job);
        System.out.println("Killing the thread.");
        throw new RuntimeException("Killing the thread.");
    }
        try{
            if(job.getName().equals("Fail")){
                if(job.getRetry()>3){
                    throw new IllegalArgumentException("Failed to process the job.");
                }
                jobQueue.enqueue(job);
                job.setRetry();
                throw new IllegalArgumentException("Retrying...."+job.getRetry());


            }


            for (int i = 0; i < 15; i++) {
                Thread.sleep(1000);
                workerState.setHeartbeat(Instant.now());
            }}
        catch(Exception e){
            System.out.println(e.getMessage());
            return;

        }
        job.setFinishedAt(LocalDateTime.now());
        job.setStatus(JobStatus.COMPLETED);
        repository.save(job);


    }
    @PreDestroy
    public void shutdown(){
        executor.shutdown();
    }

}
