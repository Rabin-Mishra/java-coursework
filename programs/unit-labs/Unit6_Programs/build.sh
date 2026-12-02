#!/bin/sh
# Build + deploy the Unit 6 web app (Linux / macOS)
# usage: export CATALINA_HOME=~/apache-tomcat-11.0.x
#        sh build.sh
set -e
rm -rf web/WEB-INF/classes
mkdir -p web/WEB-INF/classes
javac -cp "$CATALINA_HOME/lib/servlet-api.jar" \
      -d web/WEB-INF/classes src/cosmos/*.java
jar -cf cosmos.war -C web .
cp cosmos.war "$CATALINA_HOME/webapps/"
echo "Deployed: http://localhost:8080/cosmos/"
