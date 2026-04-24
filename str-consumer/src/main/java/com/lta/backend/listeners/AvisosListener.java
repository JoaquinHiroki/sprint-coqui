package com.lta.backend.listeners;

import com.lta.backend.services.MensajeService;
import com.lta.backend.sse.SseService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class AvisosListener {

    @Autowired private SseService sseService;
    @Autowired private MensajeService mensajeService;

    @KafkaListener(groupId = "group-avisos",
        topicPartitions = @TopicPartition(topic = "avisos-importantes", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
    public void urgente(String mensaje) {
        log.info("AVISOS | urgente: {}", mensaje);
        mensajeService.guardar("avisos-importantes", "urgente", mensaje);
        sseService.broadcast("avisos-importantes", "urgente", mensaje);
    }

    @KafkaListener(groupId = "group-avisos",
        topicPartitions = @TopicPartition(topic = "avisos-importantes", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
    public void general(String mensaje) {
        log.info("AVISOS | general: {}", mensaje);
        mensajeService.guardar("avisos-importantes", "general", mensaje);
        sseService.broadcast("avisos-importantes", "general", mensaje);
    }
}
