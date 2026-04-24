package com.lta.backend.services;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class TicketService {

    public void crear(String mensaje) {
        log.info("[TicketService] Creando ticket: {}", mensaje);
    }

    public void actualizar(String mensaje) {
        log.info("[TicketService] Actualizando ticket: {}", mensaje);
    }

    public void cerrar(String mensaje) {
        log.info("[TicketService] Cerrando ticket: {}", mensaje);
    }
}
