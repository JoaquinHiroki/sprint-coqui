package com.lta.backend.config;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;

@Configuration
public class KafkaAdminConfig {

    @Autowired
    private KafkaProperties kafkaProperties;

    @Bean
    public KafkaAdmin kafkaAdmin() {
        var configs = new HashMap<String, Object>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProperties.getBootstrapServers());
        return new KafkaAdmin(configs);
    }

    @Bean
    public KafkaAdmin.NewTopics topics() {
        return new KafkaAdmin.NewTopics(
            TopicBuilder.name("str-topic").partitions(2).replicas(1).build(),
            TopicBuilder.name("topico-2").partitions(2).replicas(1).build(),
            TopicBuilder.name("notas").partitions(3).replicas(1).build(),
            TopicBuilder.name("bugs").partitions(3).replicas(1).build(),
            TopicBuilder.name("avisos-importantes").partitions(2).replicas(1).build(),
            TopicBuilder.name("gestion-pacientes").partitions(3).replicas(1).build(),
            TopicBuilder.name("gestion-citas").partitions(3).replicas(1).build(),
            TopicBuilder.name("visualizacion-estado").partitions(2).replicas(1).build()
        );
    }
}
