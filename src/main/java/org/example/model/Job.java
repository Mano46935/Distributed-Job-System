package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private JobStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime finishedAt;
    private LocalDateTime startedAt;
    private LocalDateTime delay;
    private int base=0;
    private int maxDelay=100;
    private int baseDelay=2;
    private int retry;
    public Job() {
        createdAt = LocalDateTime.now();
        status = JobStatus.QUEUED;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public JobStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getFinishedAt(){
     return finishedAt;
}
public int getRetry(){
        return retry;
}
public void setRetry(){
        retry++;
}
public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt=createdAt;
}
public void setFinishedAt(LocalDateTime finishedAt){
        this.finishedAt=finishedAt;
}
public void setId(int id){
     this.id=id;
}
public void setName(String name){
     this.name=name;
}
public void setStatus(JobStatus status){
     this.status=status;
}
public void setStartedAt(LocalDateTime startedAt){
        this.startedAt=startedAt;
}
public LocalDateTime getStartedAt(){
        return startedAt;
}

    public void setDelay() {

        long delaySeconds = Math.min(
                maxDelay,
                (long) (baseDelay * Math.pow(2, retryCount - 1))
        );

        delay = LocalDateTime.now().plusSeconds(delaySeconds);
    }
    public LocalDateTime getDelay(){
    return  delay;}
}
