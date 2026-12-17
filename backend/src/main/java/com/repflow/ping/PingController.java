package com.repflow.ping;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController                 // esta classe responde requisições HTTP
public class PingController {

    @GetMapping("/ping")        // GET /ping cai neste método
    public String ping() {
        return "pong";          // o que o método retorna vira o corpo da resposta
    }
}