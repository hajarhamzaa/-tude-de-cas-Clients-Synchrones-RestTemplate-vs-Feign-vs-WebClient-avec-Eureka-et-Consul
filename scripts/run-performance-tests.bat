@echo off
echo Exécution des tests de performance...

echo Test avec 10 utilisateurs simultanés...
jmeter -n -t "%~dp0..\tests\performance-test.jmx" -l "%~dp0..\results\test-10-users.jtl" -e -o "%~dp0..\results\report-10-users"

echo.
echo Test avec 50 utilisateurs simultanés...
jmeter -n -t "%~dp0..\tests\performance-test-50.jmx" -l "%~dp0..\results\test-50-users.jtl" -e -o "%~dp0..\results\report-50-users"

echo.
echo Test avec 100 utilisateurs simultanés...
jmeter -n -t "%~dp0..\tests\performance-test-100.jmx" -l "%~dp0..\results\test-100-users.jtl" -e -o "%~dp0..\results\report-100-users"

echo.
echo Tests terminés! Rapports générés dans le dossier results.
pause
