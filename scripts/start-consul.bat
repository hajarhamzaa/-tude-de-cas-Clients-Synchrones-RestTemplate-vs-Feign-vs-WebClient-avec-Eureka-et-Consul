@echo off
echo Démarrage des services avec Consul...

echo Démarrage Consul...
docker run -d --name consul -p 8500:8500 -p 8600:8600/udp consul:latest agent -server -ui -node=server-1 -bootstrap-expect=1 -client=0.0.0.0

timeout /t 15

echo Démarrage Service Voiture avec Consul...
start "Service Voiture (Consul)" cmd /k "cd /d %~dp0..\service-voiture && mvn spring-boot:run -Dspring-boot.run.profiles=consul"

timeout /t 5

echo Démarrage Service Client avec Consul...
start "Service Client (Consul)" cmd /k "cd /d %~dp0..\service-client && mvn spring-boot:run -Dspring-boot.run.profiles=consul"

echo.
echo Services en cours de démarrage...
echo Consul UI: http://localhost:8500
echo Service Voiture: http://localhost:8081
echo Service Client: http://localhost:8082
echo.
echo Test endpoints:
echo - RestTemplate: http://localhost:8082/api/clients/1/car/rest
echo - Feign: http://localhost:8082/api/clients/1/car/feign
echo - WebClient: http://localhost:8082/api/clients/1/car/webclient

pause
