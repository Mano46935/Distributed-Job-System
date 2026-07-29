//package org.example.queue;
//
//import org.example.model.Job;
//import org.springframework.stereotype.Component;
//
//import java.util.concurrent.BlockingQueue;
//import java.util.concurrent.LinkedBlockingQueue;
//import java.util.concurrent.atomic.AtomicInteger;
//
//@Component
//public class JobQueue {
//    BlockingQueue<Job> queue= new LinkedBlockingQueue<>();
//    AtomicInteger nextId=new AtomicInteger(1);
//    public void enqueue(Job j) throws InterruptedException {
////
////        System.out.println("Job Added");
//
//        queue.put(j);
//    }
//    public Job take() throws InterruptedException {
//        return queue.take();
//
//    }
//    public void dequeue(int id){
//        Job x=queue.stream()
//                .filter(i->i.getId()==id)
//                .findFirst()
//                .orElse(null);
//
//    }
//    public int size(){
//        return queue.size();
//    }
//
//}
