package com.lta.backend.listeners;

import com.lta.backend.services.EquipoService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class EquipoListener {

    @Autowired
    private EquipoService equipoService;

    @KafkaListener(
        groupId = "group-equipo",
        topicPartitions = @TopicPartition(topic = "visualizacion-equipo", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerEstado(String mensaje) {
        log.info("EQUIPO | Partición 0 - Estado: {}", mensaje);
        equipoService.consultarEstado(mensaje);
    }

    @KafkaListener(
        groupId = "group-equipo",
        topicPartitions = @TopicPartition(topic = "visualizacion-equipo", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerHistorial(String mensaje) {
        log.info("EQUIPO | Partición 1 - Historial: {}", mensaje);
        equipoService.historialActividad(mensaje);
    }
}
