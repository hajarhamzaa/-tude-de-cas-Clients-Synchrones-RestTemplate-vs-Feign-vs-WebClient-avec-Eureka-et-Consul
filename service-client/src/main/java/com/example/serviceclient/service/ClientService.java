package com.example.serviceclient.service;

import com.example.serviceclient.client.VoitureFeignClient;
import com.example.serviceclient.model.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ClientService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private VoitureFeignClient voitureFeignClient;

    @Autowired
    private WebClient.Builder webClientBuilder;

    // Appel avec RestTemplate
    public Voiture getVoitureWithRestTemplate(int clientId) {
        String url = "http://service-voiture/api/cars/byClient/" + clientId;
        return restTemplate.getForObject(url, Voiture.class);
    }

    // Appel avec Feign
    public Voiture getVoitureWithFeign(int clientId) {
        return voitureFeignClient.getVoitureByClientId(clientId);
    }

    // Appel avec WebClient (mode synchrone avec block())
    public Voiture getVoitureWithWebClient(int clientId) {
        WebClient webClient = webClientBuilder.build();
        Mono<Voiture> mono = webClient.get()
                .uri("http://service-voiture/api/cars/byClient/" + clientId)
                .retrieve()
                .bodyToMono(Voiture.class);
        return mono.block(); // Mode synchrone pour le TP
    }
}
