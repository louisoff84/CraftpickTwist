@echo off
echo Compilation simple de CraftpickTwist

REM Configuration JAVA_HOME (corrige le chemin si besoin)
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-8.0.432.6-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

REM Vérifier que java fonctionne
java -version
if %ERRORLEVEL% neq 0 (
    echo Erreur: Java non trouve dans %JAVA_HOME%
    pause
    exit /b 1
)

REM Télécharger Spigot API manuellement si besoin
if not exist spigot-api-1.8.8.jar (
    echo.
    echo IMPORTANT: Tu dois telecharger manuellement spigot-api-1.8.8.jar
    echo Va sur: https://hub.spigotmc.org/nexus/content/repositories/snapshots/org/spigotmc/spigot-api/1.8.8-R0.1-SNAPSHOT/
    echo Telecharge le dernier .jar et renomme-le en spigot-api-1.8.8.jar dans ce dossier
    echo.
    pause
    exit /b 1
)

REM Créer les dossiers
if not exist target\classes mkdir target\classes

REM Compiler
echo Compilation en cours...
javac -cp "spigot-api-1.8.8.jar" -d target\classes ^
    src\main\java\fr\craftpick\twist\*.java ^
    src\main\java\fr\craftpick\twist\core\*.java ^
    src\main\java\fr\craftpick\twist\core\twists\*.java ^
    src\main\java\fr\craftpick\twist\bedwars\*.java ^
    src\main\java\fr\craftpick\twist\commands\*.java

if %ERRORLEVEL% neq 0 (
    echo Erreur de compilation !
    pause
    exit /b 1
)

REM Copier les ressources
copy src\main\resources\plugin.yml target\classes\ >nul 2>&1
copy src\main\resources\config.yml target\classes\ >nul 2>&1

REM Créer le JAR
cd target\classes
jar cf ..\craftpick-twist-1.0.0.jar .
cd ..\..

echo.
echo SUCCES ! JAR cree: target\craftpick-twist-1.0.0.jar
echo Tu peux le deplacer dans plugins/ de ton serveur Spigot 1.8.8
pause
