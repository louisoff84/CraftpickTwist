# Script de compilation pour CraftpickTwist
Write-Host "Compilation du plugin CraftpickTwist..." -ForegroundColor Green

# Configurer JAVA_HOME correctement
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.432.6-hotspot"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Télécharger Maven si nécessaire
$mavenDir = ".\maven"
if (!(Test-Path $mavenDir)) {
    Write-Host "Téléchargement de Maven..." -ForegroundColor Yellow
    New-Item -ItemType Directory -Path $mavenDir -Force | Out-Null
    Invoke-WebRequest -Uri "https://archive.apache.org/dist/maven/maven-3/3.8.6/binaries/apache-maven-3.8.6-bin.zip" -OutFile ".\maven.zip"
    Expand-Archive -Path ".\maven.zip" -DestinationPath ".\maven" -Force
    Remove-Item ".\maven.zip"
}

# Configurer Maven
$mavenHome = Resolve-Path ".\maven\apache-maven-3.8.6"
$env:M2_HOME = $mavenHome
$env:PATH = "$mavenHome\bin;$env:PATH"

# Compiler avec Maven
Write-Host "Compilation avec Maven..." -ForegroundColor Yellow
& "$mavenHome\bin\mvn.cmd" clean package

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation réussie ! JAR créé : target\craftpick-twist-1.0.0.jar" -ForegroundColor Green
} else {
    Write-Host "Erreur de compilation !" -ForegroundColor Red
}

Read-Host "Appuyez sur Entrée pour quitter"
