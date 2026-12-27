@echo off
title note-service 8080
cd /d "%~dp0"
set JAVA_HOME=E:\javaEnv\tool\jdk17.0.13
"E:\javaEnv\tool\jdk17.0.13\bin\java.exe" -Dfile.encoding=UTF-8 -jar algorithm-service\target\algorithm-service.jar
pause
