package com.lta.backend.services;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class PacienteService {

    public void registrar(String mensaje) {
        log.info("[PacienteService] Registrando paciente: {}", mensaje);
    }

    public void actualizar(String mensaje) {
        log.info("[PacienteService] Actualizando paciente: {}", mensaje);
    }

    public void eliminar(String mensaje) {
        log.info("[PacienteService] Eliminando paciente: {}", mensaje);
    }
}
