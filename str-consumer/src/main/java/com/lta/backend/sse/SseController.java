package com.lta.backend.sse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@CrossOrigin(origins = "*")
@RestController
public class SseController {

    @Autowired
    private SseService sseService;

    @GetMapping("/stream")
    public SseEmitter stream() {
        return sseService.addEmitter();
    }
}
