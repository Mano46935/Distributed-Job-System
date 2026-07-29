package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class FailedJobs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int failedJobid;
    private String name;
    private LocalDateTime createdAt;
    public Long getId() {
        return id;
    }

    public int getFailedJobid() {
        return failedJobid;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setName(String name){
        this.name=name;
    }

    public void setFailedJobid(int failedJobid){
        this.failedJobid=failedJobid;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt=createdAt;
    }


}
