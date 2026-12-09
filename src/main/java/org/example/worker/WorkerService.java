package org.example.worker;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.transaction.Transactional;
import org.example.messaging.JobPublisher;
import org.example.model.Job;
import org.example.model.JobStatus;
//import org.example.queue.JobQueue;
import org.example.repository.DeadLetterQueueRepo;
import org.example.repository.JobRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

//Place where the actual process takes place.
@Component
public class WorkerService {
    AtomicInteger cnt=new AtomicInteger(1);
//    ExecutorService executor= Executors.newFixedThreadPool(3);
    private final ScheduledExecutorService heartbeatScheduler =
            Executors.newScheduledThreadPool(3);
//private JobQueue jobQueue;
private JobRepository repository;
private JobPublisher jobPublisher;
//List<WorkerState> workerStates=new ArrayList<>();
Map<String,WorkerState>workerStates=new ConcurrentHashMap<>();
public WorkerService( JobRepository repository,JobPublisher jobPublisher){
//    this.jobQueue=jobQueue;
    this.repository=repository;
    this.jobPublisher=jobPublisher;
}
public Collection<WorkerState> getStates(){

    return workerStates.values();
    }
    public WorkerState getOrCreateWorkerState() {
        String workerId = Thread.currentThread().getName();

        return workerStates.computeIfAbsent(workerId, id -> {

            WorkerState state = new WorkerState(id);

            heartbeatScheduler.scheduleAtFixedRate(
                    () -> state.setHeartbeat(Instant.now()),
                    0,
                    1,
                    TimeUnit.SECONDS
            );

            return state;
        });
    }
//    @PostConstruct
//    public void startWorkers(){
////for(int i=0;i<3;i++){
////    WorkerState workerState=new WorkerState(i);
////    workerState.setStatus(WorkerStatus.IDLE);
////    workerStates.add(workerState);
////    executor.submit(new JobWorker(jobQueue,this,repository, workerState));
////}
////        executor.submit(new JobWorker(jobQueue,this,repository));
////        executor.submit(new JobWorker(jobQueue,this,repository));
////        executor.submit(new JobWorker(jobQueue,this,repository));
//
//    }
    @Transactional
    public void processJob(Job job,WorkerState workerState){

        System.out.println("RabbitMQ Job ID = " + job.getId());
        System.out.println("RabbitMQ Job Name = " + job.getName());
        System.out.println("Exists = " + repository.existsById(job.getId()));
        Job dbJob = repository.findById(job.getId())
                .orElseThrow();//Rely on the data from the database, rather than from RabbitMq.(For getting the updated version of the job(if any)).
   dbJob.setStatus(JobStatus.PROCESSING);
        repository.save(dbJob);
    if(dbJob.getName().equals("Kill")){
        dbJob.setName("HelloTest");
        repository.save(dbJob);
        System.out.println("Killing the thread.");
        throw new RuntimeException("Killing the thread.");
    }
        try{
            if(dbJob.getName().equals("Fail")){
                if(dbJob.getRetry()>3){
                    jobPublisher.publishdlq(dbJob);

                    throw new IllegalArgumentException("Failed to process the job.");
                }

                else if(!dbJob.getDelay().isAfter(LocalDateTime.now())){
//                jobQueue.enqueue(job);
                    dbJob.setRetry();
                    dbJob.setDelay();
                    repository.save(dbJob);
                    jobPublisher.publish(dbJob);

                }

            }


            for (int i = 0; i < 15; i++) {
                Thread.sleep(1000);
//                workerState.setHeartbeat(Instant.now());
            }}
        catch(Exception e){
            System.out.println(e.getMessage());
            return;

        }
        dbJob.setFinishedAt(LocalDateTime.now());
        dbJob.setStatus(JobStatus.COMPLETED);
        repository.save(dbJob);


    }
    @PreDestroy
    public void shutdown() {
        heartbeatScheduler.shutdown();
    }

}
