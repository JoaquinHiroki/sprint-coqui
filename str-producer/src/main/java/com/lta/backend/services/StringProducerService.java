package com.lta.backend.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class StringProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendToTopic(String topic, int partition, String message) {
        kafkaTemplate.send(topic, partition, "null", message).whenComplete((result, ex) -> {
            if (ex != null) {
                log.error("Error al enviar mensaje a [{}] partición {}: {}", topic, partition, ex.getMessage());
                return;
            }
            log.info("Mensaje enviado a [{}] partición {}: {}", topic, partition, message);
        });
    }

    public void sendMessage(String message) {
        String topic = message.toLowerCase().contains("topico 2") ? "topico-2" : "str-topic";
        int partition;
        if (message.toLowerCase().contains("hola")) {
            partition = 0;
        } else if (message.toLowerCase().contains("adios")) {
            partition = 1;
        } else {
            partition = 0;
        }
        kafkaTemplate.send(topic, partition, "null", message).whenComplete((result, ex) -> {
            if (ex != null) {
                log.error("Error al enviar el mensaje: {}", ex.getMessage());
                return;
            }
            log.info("Mensaje enviado con éxito a [{}] - partición {}: {}", topic, partition, message);
        });
    }
}
