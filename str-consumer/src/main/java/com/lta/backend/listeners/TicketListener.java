package com.lta.backend.listeners;

import com.lta.backend.services.TicketService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class TicketListener {

    @Autowired
    private TicketService ticketService;

    @KafkaListener(
        groupId = "group-tickets",
        topicPartitions = @TopicPartition(topic = "gestion-tickets", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerCrear(String mensaje) {
        log.info("TICKET | Partición 0 - Crear: {}", mensaje);
        ticketService.crear(mensaje);
    }

    @KafkaListener(
        groupId = "group-tickets",
        topicPartitions = @TopicPartition(topic = "gestion-tickets", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerActualizar(String mensaje) {
        log.info("TICKET | Partición 1 - Actualizar: {}", mensaje);
        ticketService.actualizar(mensaje);
    }

    @KafkaListener(
        groupId = "group-tickets",
        topicPartitions = @TopicPartition(topic = "gestion-tickets", partitions = {"2"}),
        containerFactory = "validMessageContainerFactory"
    )
    public void listenerCerrar(String mensaje) {
        log.info("TICKET | Partición 2 - Cerrar: {}", mensaje);
        ticketService.cerrar(mensaje);
    }
}
