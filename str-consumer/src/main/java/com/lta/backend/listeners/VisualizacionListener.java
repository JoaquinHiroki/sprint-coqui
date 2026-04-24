package com.lta.backend.listeners;

import com.lta.backend.services.VisualizacionService;
import com.lta.backend.sse.SseService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class VisualizacionListener {

    @Autowired private VisualizacionService visualizacionService;
    @Autowired private SseService sseService;

    @KafkaListener(groupId = "group-visualizacion",
        topicPartitions = @TopicPartition(topic = "visualizacion-estado", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerEstado(String mensaje) {
        log.info("VISUALIZACIÓN | estado: {}", mensaje);
        visualizacionService.consultarEstado(mensaje);
        sseService.broadcast("visualizacion-estado", "estado", mensaje);
    }

    @KafkaListener(groupId = "group-visualizacion",
        topicPartitions = @TopicPartition(topic = "visualizacion-estado", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerHistorial(String mensaje) {
        log.info("VISUALIZACIÓN | historial: {}", mensaje);
        visualizacionService.historialMedico(mensaje);
        sseService.broadcast("visualizacion-estado", "historial", mensaje);
    }
}
