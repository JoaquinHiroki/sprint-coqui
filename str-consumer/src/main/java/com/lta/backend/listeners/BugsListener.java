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
public class BugsListener {

    @Autowired private SseService sseService;
    @Autowired private MensajeService mensajeService;

    @KafkaListener(groupId = "group-bugs",
        topicPartitions = @TopicPartition(topic = "bugs", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
    public void nuevo(String mensaje) {
        log.info("BUGS | nuevo: {}", mensaje);
        mensajeService.guardar("bugs", "nuevo", mensaje);
        sseService.broadcast("bugs", "nuevo", mensaje);
    }

    @KafkaListener(groupId = "group-bugs",
        topicPartitions = @TopicPartition(topic = "bugs", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
    public void enProgreso(String mensaje) {
        log.info("BUGS | en-progreso: {}", mensaje);
        mensajeService.guardar("bugs", "en-progreso", mensaje);
        sseService.broadcast("bugs", "en-progreso", mensaje);
    }

    @KafkaListener(groupId = "group-bugs",
        topicPartitions = @TopicPartition(topic = "bugs", partitions = {"2"}),
        containerFactory = "validMessageContainerFactory")
    public void resuelto(String mensaje) {
        log.info("BUGS | resuelto: {}", mensaje);
        mensajeService.guardar("bugs", "resuelto", mensaje);
        sseService.broadcast("bugs", "resuelto", mensaje);
    }
}
