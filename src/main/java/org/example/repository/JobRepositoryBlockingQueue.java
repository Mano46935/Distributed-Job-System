package org.example.repository;

import org.example.model.Job;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
@Repository
public class JobRepositoryBlockingQueue {
    private final ConcurrentHashMap<Integer, Job> map =
            new ConcurrentHashMap<>();
public void addJob(Job j){
    map.put(j.getId(),j);
}
public void deleteJob(int id){
  map.remove(id);
}
public Job findById(int id){
    return map.get(id);
}
public List<Job> findAll(){
    return new ArrayList<>(map.values());
    }
}