package org.example.worker;

import org.example.model.FailedJobs;
import org.example.model.Job;
import org.example.model.JobStatus;
import org.example.repository.DeadLetterQueueRepo;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;

@Component
public class JobConsumer {
    private WorkerService process;
    private WorkerState workerState;
    private DeadLetterQueueRepo DLQ;
    public JobConsumer(WorkerService process,DeadLetterQueueRepo DLQ){
        this.process=process;

        this.DLQ=DLQ;
    }
    @RabbitListener(queues="jobs",concurrency = "3")
    public void receive(Job job){
        WorkerState workerState = process.getOrCreateWorkerState();
        if(job.getStatus()!= JobStatus.CANCELLED && job.getStatus()!=JobStatus.COMPLETED) {
            System.out.println("Job started" + job.getName());
            workerState.setCurrentJobId(job.getId());
            workerState.setStatus(WorkerStatus.WORKING);
            workerState.setHeartbeat(Instant.now());
            process.processJob(job, workerState);
            workerState.setStatus(WorkerStatus.IDLE);
            workerState.setCurrentJobId(0);
            workerState.setHeartbeat(null);
        }
    }
    @RabbitListener(queues ="dlq")
    public void receivedlq(Job job){
        FailedJobs failed = new FailedJobs();

        failed.setFailedJobid(job.getId());
        failed.setName(job.getName());
        failed.setCreatedAt(LocalDateTime.now());

        DLQ.save(failed);
    }
}
