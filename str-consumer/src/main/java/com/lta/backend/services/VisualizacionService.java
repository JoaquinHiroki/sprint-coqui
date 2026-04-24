package com.lta.backend.services;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class VisualizacionService {

    public void consultarEstado(String mensaje) {
        log.info("[VisualizacionService] Consultando estado: {}", mensaje);
    }

    public void historialMedico(String mensaje) {
        log.info("[VisualizacionService] Historial médico: {}", mensaje);
    }
}
