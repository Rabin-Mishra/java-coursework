@echo off
rem Build + deploy the Unit 6 web app (Windows)
rem usage: set CATALINA_HOME=C:\apache-tomcat-11.0.x
rem        build.bat
if exist web\WEB-INF\classes rmdir /s /q web\WEB-INF\classes
mkdir web\WEB-INF\classes
javac -cp "%CATALINA_HOME%\lib\servlet-api.jar" -d web\WEB-INF\classes src\cosmos\*.java
jar -cf cosmos.war -C web .
copy /Y cosmos.war "%CATALINA_HOME%\webapps\"
echo Deployed: http://localhost:8080/cosmos/
