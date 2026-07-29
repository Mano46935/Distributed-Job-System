package org.example.messaging;

import org.example.model.Job;
import org.example.model.JobStatus;
import org.springframework.amqp.rabbit.core.RabbitMessageOperations;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class JobPublisher {
    private final RabbitTemplate rabbitTemplate;
    public JobPublisher(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate= rabbitTemplate;
    }


    public void publish(Job job){

        rabbitTemplate.convertAndSend("jobs",job);
    }
    public void publishdlq(Job job){
        rabbitTemplate.convertAndSend("dlq",job);
    }
}
