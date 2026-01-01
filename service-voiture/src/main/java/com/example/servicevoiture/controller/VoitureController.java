package com.example.servicevoiture.controller;

import com.example.servicevoiture.model.Voiture;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/cars")
public class VoitureController {

    private final Map<Integer, Voiture> voitureDatabase = new HashMap<>();

    public VoitureController() {
        // Initialisation des données de test
        voitureDatabase.put(1, new Voiture(10, "Toyota", "Yaris", 1));
        voitureDatabase.put(2, new Voiture(20, "Renault", "Clio", 2));
        voitureDatabase.put(3, new Voiture(30, "Peugeot", "208", 3));
        voitureDatabase.put(4, new Voiture(40, "Volkswagen", "Golf", 4));
        voitureDatabase.put(5, new Voiture(50, "BMW", "Série 3", 5));
    }

    @GetMapping("/byClient/{clientId}")
    public Voiture getVoitureByClientId(@PathVariable int clientId) {
        // Simuler un temps de traitement de 20ms pour rendre les différences observables
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Voiture voiture = voitureDatabase.get(clientId);
        if (voiture != null) {
            return voiture;
        } else {
            // Retourner une voiture par défaut si le client n'est pas trouvé
            return new Voiture(0, "Inconnue", "Inconnue", clientId);
        }
    }
}
