package org.example.outbox;

import jakarta.transaction.Transactional;
import org.example.model.Outbox;
import org.example.model.OutboxStatus;
import org.example.repository.JobRepository;
import org.example.repository.OutboxRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OutboxPublisher {
    private final JobRepository repository;
    private final OutboxRepository repo;
    private final RabbitTemplate rabbitTemplate;
    OutboxPublisher(JobRepository repo1,OutboxRepository repo2,RabbitTemplate rabbitTemplate){
        repository=repo1;
        repo=repo2;
        this.rabbitTemplate=rabbitTemplate;
    }
    @Scheduled(fixedDelay=1000)
    @Transactional
    public void publishPending(){
        List<Outbox> events=repo.findByStatus(OutboxStatus.PENDING);

        for(Outbox event:events){
            try{
                rabbitTemplate.convertAndSend("jobs",repository.findById(event.getId()));
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
