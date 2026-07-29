package org.example.worker;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;
@Component
public class WorkerState {

    private int currentJobId;
    private WorkerStatus status;
    private Instant heartbeat;


    void setCurrentJobId(int currentJobId){
        this.currentJobId=currentJobId;
    }
    void setStatus(WorkerStatus status){
        this.status=this.status;
    }
    void setHeartbeat(Instant heartbeat){
        this.heartbeat=heartbeat;
    }
    Instant getHeartbeat(){
        return heartbeat;
    }
    int getCurrentJobId(){
        return currentJobId;
    }
//    int getWorkerId(){
//        return workerId;
//    }
}
