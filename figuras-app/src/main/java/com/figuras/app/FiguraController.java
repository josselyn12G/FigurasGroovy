package com.figuras.app;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/figuras")
public class FiguraController {

    private final FiguraService service;

    public FiguraController(FiguraService service) {
        this.service = service;
    }

    @GetMapping("/ejecutar")
    public List<FiguraResultado> ejecutar() {
        return service.ejecutar();
    }
}