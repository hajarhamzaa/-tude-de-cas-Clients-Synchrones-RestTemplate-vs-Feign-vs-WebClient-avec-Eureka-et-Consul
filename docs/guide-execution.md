# Guide d'Exécution Complet

## Étape par étape

### 1. Prérequis

#### Installation des outils
```bash
# Vérifier Java
java -version

# Vérifier Maven
mvn -version

# Vérifier Docker (optionnel)
docker --version

# Installer JMeter (si pas déjà fait)
# Télécharger depuis : https://jmeter.apache.org/download_jmeter.cgi
```

#### Configuration de l'environnement
- Java 17+ requis
- Maven 3.6+ configuré
- Ports disponibles : 8081, 8082, 8761, 8500

---

### 2. Compilation des projets

#### Service Voiture
```bash
cd service-voiture
mvn clean compile
mvn clean package -DskipTests
```

#### Service Client
```bash
cd service-client
mvn clean compile
mvn clean package -DskipTests
```

#### Eureka Server
```bash
cd eureka-server
mvn clean compile
mvn clean package -DskipTests
```

---

### 3. Démarrage avec Eureka

#### Méthode 1 : Scripts automatisés
```bash
cd scripts
start-eureka.bat
```

#### Méthode 2 : Manuel (3 terminaux)

**Terminal 1 - Eureka Server**
```bash
cd eureka-server
mvn spring-boot:run
```

**Terminal 2 - Service Voiture**
```bash
cd service-voiture
mvn spring-boot:run
```

**Terminal 3 - Service Client**
```bash
cd service-client
mvn spring-boot:run
```

#### Vérification
1. **Eureka UI** : http://localhost:8761
   - Devrait afficher SERVICE-VOITURE et SERVICE-CLIENT
2. **Health checks** :
   ```bash
   curl http://localhost:8761/actuator/health
   curl http://localhost:8081/actuator/health
   curl http://localhost:8082/actuator/health
   ```

---

### 4. Démarrage avec Consul

#### Prérequis Docker
```bash
# Démarrer Consul
docker run -d --name consul -p 8500:8500 -p 8600:8600/udp consul:latest agent -server -ui -node=server-1 -bootstrap-expect=1 -client=0.0.0.0
```

#### Méthode 1 : Scripts automatisés
```bash
cd scripts
start-consul.bat
```

#### Méthode 2 : Manuel

**Terminal 1 - Service Voiture (profil Consul)**
```bash
cd service-voiture
mvn spring-boot:run -Dspring-boot.run.profiles=consul
```

**Terminal 2 - Service Client (profil Consul)**
```bash
cd service-client
mvn spring-boot:run -Dspring-boot.run.profiles=consul
```

#### Vérification
1. **Consul UI** : http://localhost:8500
   - Devrait afficher service-voiture et service-client en état "passing"

---

### 5. Tests fonctionnels

#### Test manuel des endpoints
```bash
# Test RestTemplate
curl -X GET http://localhost:8082/api/clients/1/car/rest

# Test Feign
curl -X GET http://localhost:8082/api/clients/1/car/feign

# Test WebClient
curl -X GET http://localhost:8082/api/clients/1/car/webclient

# Test direct service voiture
curl -X GET http://localhost:8081/api/cars/byClient/1
```

#### Résultat attendu
```json
{
  "id": 10,
  "marque": "Toyota",
  "modele": "Yaris",
  "clientId": 1
}
```

---

### 6. Tests de performance avec JMeter

#### Préparation
1. Ouvrir JMeter
2. Fichier → Ouvrir → `tests/performance-test.jmx`
3. Configurer le nombre de threads dans chaque ThreadGroup

#### Exécution manuelle
1. **Test avec 10 utilisateurs** :
   - Thread Groups : 10 threads chacun
   - Loop Count : 100
   - Lancer le test

2. **Test avec 50 utilisateurs** :
   - Modifier les Thread Groups : 50 threads
   - Loop Count : 100
   - Lancer le test

3. **Test avec 100+ utilisateurs** :
   - Modifier les Thread Groups : 100 threads
   - Loop Count : 100
   - Surveiller l'utilisation CPU/RAM

#### Automatisation
```bash
cd scripts
run-performance-tests.bat
```

#### Lecture des résultats
- **View Results Tree** : Détail de chaque requête
- **Summary Report** : Statistiques agrégées
- **Rapports HTML** : Générés dans `results/`

---

### 7. Tests de résilience

#### Scénario 1 : Panne Service Voiture
```bash
# 1. Lancer un test de charge (JMeter ou curl en boucle)
for i in {1..1000}; do curl http://localhost:8082/api/clients/1/car/rest; done

# 2. Arrêter le service voiture (Ctrl+C dans son terminal)

# 3. Observer les erreurs pendant 20 secondes

# 4. Redémarrer le service voiture
cd service-voiture
mvn spring-boot:run

# 5. Observer la reprise automatique
```

#### Scénario 2 : Panne Discovery
```bash
# Avec Eureka
# Arrêter Eureka (Ctrl+C)
# Observer si les appels continuent (cache local)

# Avec Consul
docker stop consul
# Observer le comportement
docker start consul
```

#### Scénario 3 : Panne Service Client
```bash
# Arrêter Service Client
# Redémarrer
# Vérifier la réinscription dans Eureka/Consul
```

---

### 8. Monitoring des ressources

#### Windows (Task Manager)
1. Ouvrir Task Manager
2. Onglet "Détails"
3. Rechercher les processus java.exe
4. Surveiller CPU et Mémoire pendant les tests

#### Linux/Mac (htop)
```bash
# Installer htop si nécessaire
sudo apt-get install htop  # Ubuntu/Debian
brew install htop           # macOS

# Surveiller
htop
```

#### Avec Actuator (optionnel)
```bash
# Métriques des services
curl http://localhost:8081/actuator/metrics
curl http://localhost:8082/actuator/metrics

# Métriques spécifiques
curl http://localhost:8082/actuator/metrics/http.server.requests
```

---

### 9. Collecte des résultats

#### Performance
- Remplir les tableaux du modèle de rapport
- Captures d'écran des rapports JMeter
- Notes sur le comportement observé

#### Résilience
- Pourcentage d'erreurs pendant les pannes
- Temps de reprise après redémarrage
- Comportement du cache discovery

#### Ressources
- CPU% moyen par service
- RAM consommée par service
- Évolution avec la charge

---

### 10. Nettoyage

#### Arrêter les services
```bash
# Ctrl+C dans chaque terminal
# Ou fermer les fenêtres de commandes
```

#### Nettoyer Docker (si utilisé)
```bash
docker stop consul
docker rm consul
```

#### Réinitialiser les résultats
```bash
# Supprimer les anciens résultats
rm -rf results/*
mkdir results
```

---

## Dépannage

### Problèmes courants

#### Port déjà utilisé
```bash
# Sur Windows
netstat -ano | findstr :8081
taskkill /PID <PID> /F

# Sur Linux/Mac
lsof -ti:8081 | xargs kill -9
```

#### Services ne s'enregistrent pas
- Vérifier les logs des services
- Confirmer que Eureka/Consul est démarré
- Vérifier la configuration network

#### Timeout dans les appels
- Augmenter les timeouts dans application.yml
- Vérifier la connectivité réseau
- Confirmer que les services sont enregistrés

#### Mémoire insuffisante
- Augmenter le heap size : `-Xmx2g`
- Réduire le nombre de threads JMeter
- Surveiller la consommation mémoire

### Logs utiles

#### Activer les logs DEBUG
Dans `application.yml` :
```yaml
logging:
  level:
    org.springframework.cloud: DEBUG
    com.netflix.eureka: DEBUG
    org.springframework.web.reactive: DEBUG
```

#### Logs spécifiques
```bash
# Logs Eureka
tail -f eureka-server/logs/spring.log

# Logs services
tail -f service-voiture/logs/spring.log
tail -f service-client/logs/spring.log
```
