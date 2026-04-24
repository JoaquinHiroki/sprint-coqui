package com.lta.backend.services;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class EquipoService {

    public void consultarEstado(String mensaje) {
        log.info("[EquipoService] Estado del equipo: {}", mensaje);
    }

    public void historialActividad(String mensaje) {
        log.info("[EquipoService] Historial de actividad: {}", mensaje);
    }
}
