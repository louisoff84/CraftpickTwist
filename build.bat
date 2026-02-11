@echo off
echo Compilation du plugin CraftpickTwist...

REM Télécharger Spigot 1.8.8 API si nécessaire
if not exist spigot-1.8.8.jar (
    echo Téléchargement de Spigot 1.8.8 API...
    powershell -Command "Invoke-WebRequest -Uri 'https://hub.spigotmc.org/nexus/content/repositories/snapshots/org/spigotmc/spigot-api/1.8.8-R0.1-SNAPSHOT/spigot-api-1.8.8-R0.1-20160221.084514-16.jar' -OutFile 'spigot-1.8.8.jar'"
)

REM Créer les répertoires
if not exist target\classes mkdir target\classes
if not exist target mkdir target

REM Compiler tous les fichiers Java avec le classpath Spigot
javac -cp "spigot-1.8.8.jar" -d target\classes src\main\java\fr\craftpick\twist\*.java src\main\java\fr\craftpick\twist\core\*.java src\main\java\fr\craftpick\twist\core\twists\*.java src\main\java\fr\craftpick\twist\bedwars\*.java src\main\java\fr\craftpick\twist\commands\*.java

if %ERRORLEVEL% neq 0 (
    echo Erreur de compilation !
    pause
    exit /b 1
)

REM Créer le plugin.yml dans les classes
copy src\main\resources\plugin.yml target\classes\ >nul
copy src\main\resources\config.yml target\classes\ >nul

REM Créer le JAR
cd target\classes
jar cf ..\craftpick-twist-1.0.0.jar .
cd ..\..

echo Compilation réussie ! JAR créé : target\craftpick-twist-1.0.0.jar
pause
