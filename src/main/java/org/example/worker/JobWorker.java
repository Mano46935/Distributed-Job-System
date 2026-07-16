package org.example.worker;

import org.example.model.Job;
import org.example.queue.JobQueue;

import java.time.LocalDateTime;

public class JobWorker implements Runnable {
    private JobQueue Jobqueue;
    private WorkerService process;
    public JobWorker(JobQueue Jobqueue, WorkerService process){
        this.Jobqueue=Jobqueue;
        this.process=process;
    }



    @Override
    public void run(){
        System.out.println("Worker started: " + Thread.currentThread().getName());
        while (true) {
            Job job= null;
            try {
                job = Jobqueue.take();
                job.setStartedAt(LocalDateTime.now());
                System.out.println(job.getName()+" is being processsed by "+ Thread.currentThread().getName());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } ///if(take) is empty the thread sleeps. It is better that manually checking whether queue is empty or not.
        process.processJob(job);


        }

    }

}
