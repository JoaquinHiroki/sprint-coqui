package com.lta.backend.Controllers;

import com.lta.backend.services.StringProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producer")
public class StringProducerController {

    @Autowired
    private StringProducerService stringProducerService;

    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody String message) {
        stringProducerService.sendMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/notas/{accion}")
    public ResponseEntity<?> sendNota(@PathVariable String accion, @RequestBody String mensaje) {
        int particion = switch (accion.toLowerCase()) {
            case "crear"    -> 0;
            case "editar"   -> 1;
            case "eliminar" -> 2;
            default -> 0;
        };
        stringProducerService.sendToTopic("notas", particion, mensaje);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/bugs/{accion}")
    public ResponseEntity<?> sendBug(@PathVariable String accion, @RequestBody String mensaje) {
        int particion = switch (accion.toLowerCase()) {
            case "nuevo"       -> 0;
            case "en-progreso" -> 1;
            case "resuelto"    -> 2;
            default -> 0;
        };
        stringProducerService.sendToTopic("bugs", particion, mensaje);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/avisos/{accion}")
    public ResponseEntity<?> sendAviso(@PathVariable String accion, @RequestBody String mensaje) {
        int particion = switch (accion.toLowerCase()) {
            case "urgente" -> 0;
            case "general" -> 1;
            default -> 0;
        };
        stringProducerService.sendToTopic("avisos-importantes", particion, mensaje);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/pacientes/{accion}")
    public ResponseEntity<?> sendPaciente(@PathVariable String accion, @RequestBody String mensaje) {
        int particion = switch (accion.toLowerCase()) {
            case "registro"       -> 0;
            case "actualizacion"  -> 1;
            case "eliminacion"    -> 2;
            default -> 0;
        };
        stringProducerService.sendToTopic("gestion-pacientes", particion, mensaje);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/citas/{accion}")
    public ResponseEntity<?> sendCita(@PathVariable String accion, @RequestBody String mensaje) {
        int particion = switch (accion.toLowerCase()) {
            case "creacion"       -> 0;
            case "cancelacion"    -> 1;
            case "reprogramacion" -> 2;
            default -> 0;
        };
        stringProducerService.sendToTopic("gestion-citas", particion, mensaje);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/visualizacion/{accion}")
    public ResponseEntity<?> sendVisualizacion(@PathVariable String accion, @RequestBody String mensaje) {
        int particion = switch (accion.toLowerCase()) {
            case "estado"    -> 0;
            case "historial" -> 1;
            default -> 0;
        };
        stringProducerService.sendToTopic("visualizacion-estado", particion, mensaje);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
