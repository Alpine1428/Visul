@if "%DEBUG%"=="" @echo off
set APP_HOME=%~dp0
set JAR=%APP_HOME%gradle\wrapper\gradle-wrapper.jar
if not exist "%JAR%" ( where gradle >nul 2>nul && gradle wrapper --gradle-version 8.8 || ( echo No wrapper & exit /b 1 ) )
"%JAVA_HOME%\bin\java.exe" -Xmx64m -Xms64m -classpath "%JAR%" org.gradle.wrapper.GradleWrapperMain %*
