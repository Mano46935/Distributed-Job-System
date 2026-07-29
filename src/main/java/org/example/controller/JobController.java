package org.example.controller;

import org.example.model.FailedJobs;
import org.springframework.web.bind.annotation.*;
import org.example.model.Job;
import org.example.service.JobService;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {
    private final JobService service;
    public JobController(JobService service){
        this.service=service;
    }
    @GetMapping
    public List<Job> getJobs(){
        return service.getJobs();
    }
    @GetMapping("/{jobId}")
    public Job getJob(@PathVariable int jobId){
        return service.getJob(jobId);
    }
    @PostMapping
    public Job addJob(@RequestBody Job job){
        return service.addJob(job);
    }
    @DeleteMapping("/{jobId}")
    public String deleteJob(@PathVariable int jobId) {
        return service.deleteJob(jobId);
    }
    @GetMapping("/failedJobs")
    public List<FailedJobs> getDLQ(){
        return service.getDLQ();
    }


}
