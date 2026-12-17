@echo off
if not exist bin mkdir bin
javac -encoding UTF-8 -cp "biuoop-1.4.jar" -d bin src\*.java
if errorlevel 1 exit /b 1
java -cp "bin;biuoop-1.4.jar" ArkanoidGame %*
