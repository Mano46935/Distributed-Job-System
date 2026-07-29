package org.example.service;
import jakarta.transaction.Transactional;
import org.example.messaging.JobPublisher;
import org.example.model.FailedJobs;
import org.example.model.Job;
import org.example.model.JobStatus;
//import org.example.queue.JobQueue;
import org.example.repository.DeadLetterQueueRepo;
import org.example.repository.JobRepository;
//import org.example.repository.JobRepositoryBlockingQueue;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private JobRepository repository;
    private DeadLetterQueueRepo DLQ;
//    private JobQueue jobQueue;
private JobPublisher jobPublisher;
    public JobService(JobRepository repository, JobPublisher jobPublisher,DeadLetterQueueRepo DLQ)
    {
        this.repository=repository;
        this.DLQ=DLQ;

        this.jobPublisher=jobPublisher;
    }

    public List<Job> getJobs(){
        return repository.findAll();

    }
    public Job getJob(int id){

        return repository.findById(id).orElse(null);
    }
    public Job addJob(Job job1){
        repository.save(job1);

//       jobQueue.enqueue(job1);

        jobPublisher.publish(job1);


        return job1;
    }
    @Transactional
    public String deleteJob(int id){
        Job job=getJob(id);
        if(job!=null)
        job.setStatus(JobStatus.CANCELLED);
//        jobQueue.dequeue(id);
        repository.save(job);

         return "Deleted";
    }
    // DLQ operations
    public List<FailedJobs> getDLQ(){
        return DLQ.findAll();
    }

}
