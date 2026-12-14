@echo off
setlocal EnableExtensions EnableDelayedExpansion
set "GRADLE_VERSION=9.6.0"
if "%GRADLE_USER_HOME%"=="" set "GRADLE_USER_HOME=%USERPROFILE%\.gradle"

where gradle >nul 2>nul
if not errorlevel 1 (
    gradle --version | findstr /C:"Gradle %GRADLE_VERSION%" >nul
    if not errorlevel 1 (
        gradle %*
        exit /b !ERRORLEVEL!
    )
)

set "GRADLE_DIR=%GRADLE_USER_HOME%\manual-gradle\gradle-%GRADLE_VERSION%"
if not exist "%GRADLE_DIR%\bin\gradle.bat" (
    if not exist "%GRADLE_USER_HOME%\manual-gradle" mkdir "%GRADLE_USER_HOME%\manual-gradle"
    powershell -NoProfile -ExecutionPolicy Bypass -Command "$u='https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip'; $z='%GRADLE_USER_HOME%\manual-gradle\gradle-%GRADLE_VERSION%-bin.zip'; Invoke-WebRequest -Uri $u -OutFile $z; Expand-Archive -Path $z -DestinationPath '%GRADLE_USER_HOME%\manual-gradle' -Force"
    if errorlevel 1 exit /b 1
)
call "%GRADLE_DIR%\bin\gradle.bat" %*
exit /b !ERRORLEVEL!
