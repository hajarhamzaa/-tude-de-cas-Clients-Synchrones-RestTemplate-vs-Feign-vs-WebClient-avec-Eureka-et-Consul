@echo off
echo Test des endpoints...

echo === Test RestTemplate ===
curl -X GET http://localhost:8082/api/clients/1/car/rest
echo.

echo === Test Feign ===
curl -X GET http://localhost:8082/api/clients/1/car/feign
echo.

echo === Test WebClient ===
curl -X GET http://localhost:8082/api/clients/1/car/webclient
echo.

echo === Test Service Voiture direct ===
curl -X GET http://localhost:8081/api/cars/byClient/1
echo.

pause
