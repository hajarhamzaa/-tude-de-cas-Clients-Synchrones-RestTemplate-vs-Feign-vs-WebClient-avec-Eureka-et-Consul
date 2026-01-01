package com.example.serviceclient.client;

import com.example.serviceclient.model.Voiture;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "service-voiture")
public interface VoitureFeignClient {

    @GetMapping("/api/cars/byClient/{clientId}")
    Voiture getVoitureByClientId(@PathVariable("clientId") int clientId);
}
