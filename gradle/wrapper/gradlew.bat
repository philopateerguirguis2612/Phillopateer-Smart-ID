@echo off
set DIRNAME=%~dp0
set APP_HOME=%DIRNAME%
set GRADLE_WRAPPER=gradle\wrapper\gradle-wrapper.jar

if not exist "%APP_HOME%%GRADLE_WRAPPER%" (
    echo Gradle wrapper JAR is missing.
    echo Please generate the wrapper using Gradle.
    exit /b 1
)

java -classpath "%APP_HOME%%GRADLE_WRAPPER%" org.gradle.wrapper.GradleWrapperMain %*