package com.ecom.order_service.Config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic orderTopic()
    {
        return TopicBuilder
                .name("order-event")
                .partitions(3)
                .replicas(1)
                .build();
    }

}
