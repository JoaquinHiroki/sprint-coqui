package com.lta.backend.listeners;

import com.lta.backend.services.CitaService;
import com.lta.backend.sse.SseService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class CitaListener {

    @Autowired private CitaService citaService;
    @Autowired private SseService sseService;

    @KafkaListener(groupId = "group-citas",
        topicPartitions = @TopicPartition(topic = "gestion-citas", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerCreacion(String mensaje) {
        log.info("CITA | creacion: {}", mensaje);
        citaService.crear(mensaje);
        sseService.broadcast("gestion-citas", "creacion", mensaje);
    }

    @KafkaListener(groupId = "group-citas",
        topicPartitions = @TopicPartition(topic = "gestion-citas", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerCancelacion(String mensaje) {
        log.info("CITA | cancelacion: {}", mensaje);
        citaService.cancelar(mensaje);
        sseService.broadcast("gestion-citas", "cancelacion", mensaje);
    }

    @KafkaListener(groupId = "group-citas",
        topicPartitions = @TopicPartition(topic = "gestion-citas", partitions = {"2"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerReprogramacion(String mensaje) {
        log.info("CITA | reprogramacion: {}", mensaje);
        citaService.reprogramar(mensaje);
        sseService.broadcast("gestion-citas", "reprogramacion", mensaje);
    }
}
