# Modèle de Rapport d'Analyse

## Table des matières
1. Introduction
2. Architecture mise en place
3. Tests de performance
4. Tests de résilience
5. Analyse comparative
6. Conclusion

---

## 1. Introduction

### Contexte
Ce rapport présente les résultats d'une étude comparative entre trois clients HTTP synchrones dans un environnement de microservices : RestTemplate, Feign et WebClient.

### Objectifs
- Comparer les performances (latence, débit)
- Évaluer la consommation de ressources (CPU, mémoire)
- Tester la résilience face aux pannes
- Analyser la simplicité de mise en œuvre et de maintenance

---

## 2. Architecture mise en place

### Services implémentés
- **Service Voiture** (port 8081) : API REST exposant les données de voitures
- **Service Client** (port 8082) : Consommateur avec 3 implémentations
- **Eureka Server** (port 8761) : Service discovery
- **Consul** (port 8500) : Alternative service discovery

### Configuration technique
- Java 17
- Spring Boot 3.2.0
- Spring Cloud 2023.0.0
- Maven 3.6+

---

## 3. Tests de performance

### 3.1 Méthodologie
- **Outil** : Apache JMeter
- **Scénarios** : 10, 50, 100, 200 utilisateurs simultanés
- **Durée** : 100 requêtes par thread
- **Mesures** : Temps moyen, P95, débit

### 3.2 Résultats avec Eureka

#### Tableau 1 - Performance (Eureka)
| Client HTTP | Temps moyen (ms) | P95 (ms) | Débit (req/s) | CPU (%) | RAM (MB) |
|-------------|------------------|----------|---------------|----------|----------|
| RestTemplate | [à remplir] | [à remplir] | [à remplir] | [à remplir] | [à remplir] |
| Feign | [à remplir] | [à remplir] | [à remplir] | [à remplir] | [à remplir] |
| WebClient | [à remplir] | [à remplir] | [à remplir] | [à remplir] | [à remplir] |

### 3.3 Résultats avec Consul

#### Tableau 2 - Performance (Consul)
| Client HTTP | Temps moyen (ms) | P95 (ms) | Débit (req/s) | CPU (%) | RAM (MB) |
|-------------|------------------|----------|---------------|----------|----------|
| RestTemplate | [à remplir] | [à remplir] | [à remplir] | [à remplir] | [à remplir] |
| Feign | [à remplir] | [à remplir] | [à remplir] | [à remplir] | [à remplir] |
| WebClient | [à remplir] | [à remplir] | [à remplir] | [à remplir] | [à remplir] |

---

## 4. Tests de résilience

### 4.1 Scénarios testés

#### Panne du Service Voiture
- **Description** : Arrêt du service voiture pendant 20 secondes
- **Observations** :
  - RestTemplate : [à décrire]
  - Feign : [à décrire]
  - WebClient : [à décrire]

#### Panne du serveur de découverte
- **Description** : Arrêt d'Eureka/Consul pendant les tests
- **Observations** :
  - Comportement avec cache local : [à décrire]
  - Impact sur les performances : [à décrire]

#### Panne du Service Client
- **Description** : Arrêt et redémarrage du service client
- **Observations** :
  - Temps de ré-enregistrement : [à décrire]
  - Reprise automatique : [à décrire]

### 4.2 Tableau récapitulatif

#### Tableau 3 - Résilience
| Scénario | RestTemplate | Feign | WebClient |
|----------|--------------|-------|-----------|
| Panne service-voiture | [échec%/reprise] | [échec%/reprise] | [échec%/reprise] |
| Panne discovery | [comportement] | [comportement] | [comportement] |
| Panne service-client | [reprise] | [reprise] | [reprise] |

---

## 5. Analyse comparative

### 5.1 Performance

#### Latence
- **Meilleure latence** : [client] avec [X]ms en moyenne
- **P95 le plus bas** : [client] avec [X]ms
- **Analyse** : [commentaires sur les différences observées]

#### Débit
- **Débit maximal** : [client] avec [X] req/s
- **Évolution avec la charge** : [commentaires]

#### Ressources
- **CPU le plus efficace** : [client] avec [X]%
- **Mémoire la plus faible** : [client] avec [X]MB

### 5.2 Impact du discovery

#### Eureka vs Consul
- **Latence** : [différence en ms]
- **Stabilité** : [observations]
- **Reprise après panne** : [comparaison]

### 5.3 Simplicité

#### Tableau 4 - Simplicité d'implémentation
| Critère | RestTemplate | Feign | WebClient |
|---------|--------------|-------|-----------|
| Lignes de code | [nombre] | [nombre] | [nombre] |
| Configuration | [complexité] | [complexité] | [complexité] |
| Lisibilité | [note/10] | [note/10] | [note/10] |
| Maintenance | [note/10] | [note/10] | [note/10] |

---

## 6. Conclusion

### 6.1 Résultats principaux

#### Performance
- **Client le plus performant** : [client]
- **Meilleur rapport performance/ressources** : [client]

#### Résilience
- **Comportement le plus robuste** : [client]
- **Reprise la plus rapide** : [client]

#### Simplicité
- **Plus simple à implémenter** : [client]
- **Plus facile à maintenir** : [client]

### 6.2 Recommandations

#### Pour un projet nouveau
- **Recommandation principale** : [client avec justification]
- **Cas d'usage spécifique** : [client pour cas particulier]

#### Pour un projet existant
- **Migration recommandée** : [oui/non avec conditions]
- **Stratégie de transition** : [approche recommandée]

### 6.3 Perspectives

#### Évolutions possibles
- Tests avec charges plus élevées
- Intégration de circuit breakers
- Tests en environnement distribué

#### Limites de l'étude
- Environnement local uniquement
- Charge artificielle
- Tests de courte durée

---

## Annexes

### A. Configuration matérielle de test
- CPU : [à préciser]
- RAM : [à préciser]
- OS : [à préciser]
- JVM : [version et options]

### B. Scripts de test
- Fichiers JMeter utilisés
- Scripts de monitoring

### C. Résultats bruts
- Logs complets des tests
- Captures d'écran des dashboards
