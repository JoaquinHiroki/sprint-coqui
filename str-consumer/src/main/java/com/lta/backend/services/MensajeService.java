package com.lta.backend.services;

import com.lta.backend.model.Mensaje;
import com.lta.backend.repository.MensajeRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class MensajeService {

    @Autowired
    private MensajeRepository mensajeRepository;

    public void guardar(String topico, String accion, String contenido) {
        Mensaje mensaje = Mensaje.builder()
                .topico(topico)
                .accion(accion)
                .contenido(contenido)
                .build();
        mensajeRepository.save(mensaje);
        log.info("Guardado en DB — topico={} accion={} contenido={}", topico, accion, contenido);
    }
}
