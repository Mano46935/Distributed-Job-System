//package org.example.worker;
//
//import org.example.model.Job;
////import org.example.queue.JobQueue;
//import org.example.repository.JobRepository;
//
//import java.time.Instant;
//import java.time.LocalDateTime;
//import java.util.concurrent.Executors;
//import java.util.concurrent.ScheduledExecutorService;
//import java.util.concurrent.TimeUnit;
//
//public class JobWorker implements Runnable {
////    private JobQueue Jobqueue;
//    private WorkerService process;
//    private JobRepository repository;
//    private WorkerState workerState;
////    ScheduledExecutorService heartbeatscheduler= Executors.newScheduledThreadPool((1));
//    public JobWorker( WorkerService process,JobRepository repository,WorkerState workerState){
////        this.Jobqueue=Jobqueue;
//        this.process=process;
//        this.repository=repository;
//        this.workerState=workerState;
//
//    }
//
//
//
//
//    @Override
//    public void run(){
//        System.out.println("Worker started: " + Thread.currentThread().getName());
////        heartbeatscheduler.scheduleAtFixedRate(()->workerState.setHeartbeat(Instant.now()),0,5, TimeUnit.SECONDS);
//        while (true) {
//            Job job= null;
//            try {
////                job = Jobqueue.take();  ///if(take) is empty the thread sleeps. It is better that manually checking whether queue is empty or not.
//                workerState.setCurrentJobId(job.getId());
//                workerState.setStatus(WorkerStatus.WORKING);
//                workerState.setHeartbeat(Instant.now());
//
//                job.setStartedAt(LocalDateTime.now());
//                repository.save(job);
//                System.out.println(job.getName()+" is being processsed by "+ Thread.currentThread().getName());
//            } catch (InterruptedException e) {
////                heartbeatscheduler.shutdownNow();
//                throw new RuntimeException(e);
//            }
//        process.processJob(job,workerState);
//
//            workerState.setStatus(WorkerStatus.IDLE);
//            workerState.setCurrentJobId(0);
//            workerState.setHeartbeat(null);
//        }
//
//    }
//
//}
