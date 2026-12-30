@echo off
set "JAVA_HOME=E:\downlods\jdk-27_windows-x64_bin\jdk-27.0.1.1"
set "PATH=%JAVA_HOME%\bin;E:\downlods\apache-maven-3.10.3-bin\apache-maven-3.10.3\bin;%PATH%"
cd /d "%~dp0"
echo === Java Version ===
java -version
echo.
echo === Maven Version ===
mvn -version
echo.
echo === Building MummyChappal ===
mvn clean package
echo.
pause
