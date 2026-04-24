package com.lta.backend.services;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class NotaService {

    public void crear(String mensaje) {
        log.info("[NotaService] Creando nota: {}", mensaje);
    }

    public void editar(String mensaje) {
        log.info("[NotaService] Editando nota: {}", mensaje);
    }

    public void eliminar(String mensaje) {
        log.info("[NotaService] Eliminando nota: {}", mensaje);
    }
}
