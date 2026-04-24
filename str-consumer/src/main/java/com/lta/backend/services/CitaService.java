package com.lta.backend.services;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class CitaService {

    public void crear(String mensaje) {
        log.info("[CitaService] Creando cita: {}", mensaje);
    }

    public void cancelar(String mensaje) {
        log.info("[CitaService] Cancelando cita: {}", mensaje);
    }

    public void reprogramar(String mensaje) {
        log.info("[CitaService] Reprogramando cita: {}", mensaje);
    }
}
