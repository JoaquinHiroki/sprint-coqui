package com.lta.backend.listeners;

import com.lta.backend.services.PacienteService;
import com.lta.backend.sse.SseService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class PacienteListener {

    @Autowired private PacienteService pacienteService;
    @Autowired private SseService sseService;

    @KafkaListener(groupId = "group-pacientes",
        topicPartitions = @TopicPartition(topic = "gestion-pacientes", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerRegistro(String mensaje) {
        log.info("PACIENTE | registro: {}", mensaje);
        pacienteService.registrar(mensaje);
        sseService.broadcast("gestion-pacientes", "registro", mensaje);
    }

    @KafkaListener(groupId = "group-pacientes",
        topicPartitions = @TopicPartition(topic = "gestion-pacientes", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerActualizacion(String mensaje) {
        log.info("PACIENTE | actualizacion: {}", mensaje);
        pacienteService.actualizar(mensaje);
        sseService.broadcast("gestion-pacientes", "actualizacion", mensaje);
    }

    @KafkaListener(groupId = "group-pacientes",
        topicPartitions = @TopicPartition(topic = "gestion-pacientes", partitions = {"2"}),
        containerFactory = "validMessageContainerFactory")
    public void listenerEliminacion(String mensaje) {
        log.info("PACIENTE | eliminacion: {}", mensaje);
        pacienteService.eliminar(mensaje);
        sseService.broadcast("gestion-pacientes", "eliminacion", mensaje);
    }
}
