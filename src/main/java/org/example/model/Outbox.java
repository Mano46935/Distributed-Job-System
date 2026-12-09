package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.List;

@Entity
public class Outbox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int jobId;
    private OutboxStatus status;
    public void setStatus(OutboxStatus status){
        this.status=status;
    }
    public void setJobId(int jobId){
        this.jobId=jobId;
    }
    public int getId(){
        return id;
    }



}
