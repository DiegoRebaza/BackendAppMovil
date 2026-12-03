@echo off
title Master Martini - Abrir microservicios
echo Iniciando microservicios...

start "Cursos" cmd /k "cd cursos-service && mvnw.cmd spring-boot:run"
timeout /t 6 /nobreak > nul

start "Usuarios" cmd /k "cd usuarios-service && mvnw.cmd spring-boot:run"
timeout /t 6 /nobreak > nul

start "Gateway" cmd /k "cd gateway && mvnw.cmd spring-boot:run"
timeout /t 6 /nobreak > nul

echo Todos los servicios fueron lanzados. Revisa las ventanas individuales.
pause