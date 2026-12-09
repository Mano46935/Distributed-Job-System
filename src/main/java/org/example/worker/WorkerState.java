package org.example.worker;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

public class WorkerState {
    public String workerId;
    private int currentJobId;
    private WorkerStatus status;
    private Instant heartbeat;
    public WorkerState(String workerId) {
        this.workerId = workerId;
    }

    void setCurrentJobId(int currentJobId){
        this.currentJobId=currentJobId;
    }
    void setStatus(WorkerStatus status){
        this.status=status;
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
