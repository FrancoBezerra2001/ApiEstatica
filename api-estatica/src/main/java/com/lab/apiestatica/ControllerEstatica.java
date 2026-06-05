package com.lab.apiestatica;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ControllerEstatica {

    @GetMapping("/dados")
    public Map<String, Object> getDadoEstatico() {
        return Map.of(
            "status", "Sucesso",
            "mensagem", "Retornando dados estáticos diretamente do container no Codespaces!",
            "tecnologia", "Spring Boot + Docker"
        );
    }
}