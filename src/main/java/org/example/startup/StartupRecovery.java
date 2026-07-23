package org.example.startup;

import org.example.model.Job;
import org.example.model.JobStatus;
import org.example.queue.JobQueue;
import org.example.repository.JobRepository;
import org.example.worker.WorkerService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StartupRecovery {
    private final JobQueue jobQueue;
    private final JobRepository repository;
    public StartupRecovery(JobQueue jobQueue,JobRepository repository){
        this.jobQueue=jobQueue;
        this.repository=repository;
    }
    @EventListener(ApplicationReadyEvent.class)
    public void recover(){
        List<Job> jobs=repository.findAll();
        for(Job job:jobs){
            if(job.getStatus()== JobStatus.QUEUED || job.getStatus()==JobStatus.PROCESSING){
                try {
                    jobQueue.enqueue(job);
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }
            }
        }



    }

}
