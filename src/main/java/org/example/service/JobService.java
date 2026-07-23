package org.example.service;
import org.example.model.Job;
import org.example.queue.JobQueue;
import org.example.repository.JobRepository;
//import org.example.repository.JobRepositoryBlockingQueue;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private JobRepository repository;
    private JobQueue jobQueue;

    public JobService(JobRepository repository, JobQueue jobQueue){
        this.repository=repository;
        this.jobQueue=jobQueue;

    }
    public List<Job> getJobs(){
        return repository.findAll();

    }
    public Job getJob(int id){

        return repository.findById(id).orElse(null);
    }
    public Job addJob(Job job1){
        repository.save(job1);
        try{
       jobQueue.enqueue(job1);}
        catch(InterruptedException e){
            System.out.println(e.getMessage());
        }

        return job1;
    }
    public String deleteJob(int id){
        jobQueue.dequeue(id);
        repository.deleteById(id);

         return "Deleted";
    }
}
