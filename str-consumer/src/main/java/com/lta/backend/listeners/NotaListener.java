package com.lta.backend.listeners;

import com.lta.backend.services.NotaService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class NotaListener {

    @Autowired
    private NotaService notaService;

    @KafkaListener(
        groupId = "group-notas",
        topicPartitions = @TopicPartition(topic = "gestion-notas", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerCrear(String mensaje) {
        log.info("NOTA | Partición 0 - Crear: {}", mensaje);
        notaService.crear(mensaje);
    }

    @KafkaListener(
        groupId = "group-notas",
        topicPartitions = @TopicPartition(topic = "gestion-notas", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerEditar(String mensaje) {
        log.info("NOTA | Partición 1 - Editar: {}", mensaje);
        notaService.editar(mensaje);
    }

    @KafkaListener(
        groupId = "group-notas",
        topicPartitions = @TopicPartition(topic = "gestion-notas", partitions = {"2"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerEliminar(String mensaje) {
        log.info("NOTA | Partición 2 - Eliminar: {}", mensaje);
        notaService.eliminar(mensaje);
    }
}
