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
public class NotasListener {

    @Autowired private SseService sseService;
    @Autowired private MensajeService mensajeService;

    @KafkaListener(groupId = "group-notas",
        topicPartitions = @TopicPartition(topic = "notas", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
    public void crear(String mensaje) {
        log.info("NOTAS | crear: {}", mensaje);
        mensajeService.guardar("notas", "crear", mensaje);
        sseService.broadcast("notas", "crear", mensaje);
    }

    @KafkaListener(groupId = "group-notas",
        topicPartitions = @TopicPartition(topic = "notas", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
    public void editar(String mensaje) {
        log.info("NOTAS | editar: {}", mensaje);
        mensajeService.guardar("notas", "editar", mensaje);
        sseService.broadcast("notas", "editar", mensaje);
    }

    @KafkaListener(groupId = "group-notas",
        topicPartitions = @TopicPartition(topic = "notas", partitions = {"2"}),
        containerFactory = "validMessageContainerFactory")
    public void eliminar(String mensaje) {
        log.info("NOTAS | eliminar: {}", mensaje);
        mensajeService.guardar("notas", "eliminar", mensaje);
        sseService.broadcast("notas", "eliminar", mensaje);
    }
}
