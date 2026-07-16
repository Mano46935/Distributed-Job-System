package org.example.service;
import org.example.model.Job;
import org.example.queue.JobQueue;
import org.example.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private JobRepository repository;
    private JobQueue jobQueue;

    public JobService(JobRepository repository,JobQueue jobQueue){
        this.repository=repository;
        this.jobQueue=jobQueue;

    }
    public List<Job> getJobs(){
        return repository.findAll();

    }
    public Job getJob(int id){

        return repository.findById(id);
    }
    public Job addJob(Job job1){
        try{
       jobQueue.enqueue(job1);}
        catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
       repository.addJob(job1);
        return job1;
    }
    public String deleteJob(int id){
        jobQueue.dequeue(id);
        repository.deleteJob(id);

         return "Deleted";
    }
}
