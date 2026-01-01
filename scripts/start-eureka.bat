@echo off
echo Démarrage des services avec Eureka...

echo Démarrage Eureka Server...
start "Eureka Server" cmd /k "cd /d %~dp0..\eureka-server && mvn spring-boot:run"

timeout /t 10

echo Démarrage Service Voiture...
start "Service Voiture" cmd /k "cd /d %~dp0..\service-voiture && mvn spring-boot:run"

timeout /t 5

echo Démarrage Service Client...
start "Service Client" cmd /k "cd /d %~dp0..\service-client && mvn spring-boot:run"

echo.
echo Services en cours de démarrage...
echo Eureka UI: http://localhost:8761
echo Service Voiture: http://localhost:8081
echo Service Client: http://localhost:8082
echo.
echo Test endpoints:
echo - RestTemplate: http://localhost:8082/api/clients/1/car/rest
echo - Feign: http://localhost:8082/api/clients/1/car/feign
echo - WebClient: http://localhost:8082/api/clients/1/car/webclient

pause
