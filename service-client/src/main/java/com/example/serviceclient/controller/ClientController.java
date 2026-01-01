package com.example.serviceclient.controller;

import com.example.serviceclient.model.Voiture;
import com.example.serviceclient.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping("/{id}/car/rest")
    public Voiture getCarWithRestTemplate(@PathVariable int id) {
        return clientService.getVoitureWithRestTemplate(id);
    }

    @GetMapping("/{id}/car/feign")
    public Voiture getCarWithFeign(@PathVariable int id) {
        return clientService.getVoitureWithFeign(id);
    }

    @GetMapping("/{id}/car/webclient")
    public Voiture getCarWithWebClient(@PathVariable int id) {
        return clientService.getVoitureWithWebClient(id);
    }
}
