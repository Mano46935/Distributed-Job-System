package org.example.worker;

import java.time.Instant;

public class WorkerState {
    private int workerId;
    private int currentJobId;
    private WorkerStatus status;
    private Instant heartbeat;

    WorkerState(int workerId){
this.workerId=workerId;
    }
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
    int getWorkerId(){
        return workerId;
    }
}
