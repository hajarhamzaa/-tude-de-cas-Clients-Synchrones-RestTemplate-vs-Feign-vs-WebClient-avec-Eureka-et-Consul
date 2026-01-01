# Étude de Cas : Clients Synchrones (RestTemplate vs Feign vs WebClient) avec Eureka et Consul

## Objectifs pédagogiques

- Implémenter deux microservices communiquant synchroniquement
- Configurer la découverte de services avec Eureka et avec Consul
- Implémenter 3 clients HTTP côté Service Client : RestTemplate, Feign, WebClient
- Réaliser des tests de performance (latence / débit) et collecter des métriques
- Tester la résilience (panne service voiture, panne discovery, etc.) et analyser les résultats

## Architecture

### Services créés
- **Service Voiture** (port 8081) : Expose l'API des voitures
- **Service Client** (port 8082) : Consomme l'API Voiture avec 3 techniques
- **Eureka Server** (port 8761) : Serveur de découverte
- **Consul** (port 8500) : Alternative de découverte de services

### Flux principal
Service Client → (RestTemplate / Feign / WebClient) → Service Voiture
Résolution du nom logique via Eureka ou Consul

## Prérequis

- Java 17+ (ou 11+)
- Maven 3.6+
- Un IDE (IntelliJ/Eclipse)
- Postman ou curl
- JMeter (recommandé) pour les tests de charge
- Docker (optionnel) pour Consul
- (Optionnel) Prometheus + Grafana pour métriques

## Démarrage rapide

### Avec Eureka
```bash
# Lancer tous les services avec Eureka
cd scripts
./start-eureka.bat
```

### Avec Consul
```bash
# Lancer tous les services avec Consul
cd scripts
./start-consul.bat
```

## Endpoints de test

### Service Voiture
- `GET http://localhost:8081/api/cars/byClient/{clientId}`

### Service Client
- `GET http://localhost:8082/api/clients/{id}/car/rest` (RestTemplate)
- `GET http://localhost:8082/api/clients/{id}/car/feign` (Feign)
- `GET http://localhost:8082/api/clients/{id}/car/webclient` (WebClient)

### Interfaces d'administration
- **Eureka UI** : http://localhost:8761
- **Consul UI** : http://localhost:8500

## Tests

### Tests manuels
```bash
cd scripts
./test-endpoints.bat
```

### Tests de performance
```bash
cd scripts
./run-performance-tests.bat
```

## Structure du projet

```
├── service-voiture/          # Microservice Voiture
│   ├── src/main/java/
│   │   └── com/example/servicevoiture/
│   │       ├── controller/
│   │       ├── model/
│   │       └── ServiceVoitureApplication.java
│   └── pom.xml
├── service-client/           # Microservice Client
│   ├── src/main/java/
│   │   └── com/example/serviceclient/
│   │       ├── client/       # Feign client
│   │       ├── config/       # Configuration beans
│   │       ├── controller/
│   │       ├── model/
│   │       ├── service/      # Implémentations des 3 clients
│   │       └── ServiceClientApplication.java
│   └── pom.xml
├── eureka-server/            # Serveur Eureka
│   ├── src/main/java/
│   │   └── com/example/eurekaserver/
│   │       └── EurekaServerApplication.java
│   └── pom.xml
├── scripts/                  # Scripts de démarrage et tests
│   ├── start-eureka.bat
│   ├── start-consul.bat
│   ├── test-endpoints.bat
│   └── run-performance-tests.bat
├── tests/                    # Fichiers de test JMeter
│   └── performance-test.jmx
├── results/                   # Résultats des tests
├── docker-compose.yml        # Configuration Docker
└── README.md
```

## Configuration

### Profils disponibles
- **default** : Configuration Eureka
- **consul** : Configuration Consul (utiliser `application-consul.yml`)

### Ports par défaut
- Eureka Server : 8761
- Service Voiture : 8081
- Service Client : 8082
- Consul : 8500


