Unit 6 - Servlets and JSP : one web application called cosmos

Requirements: JDK 17+, Apache Tomcat 11 (or 10.1), MySQL with the Unit 5 cosmos database (for /students).

1. export CATALINA_HOME=/path/to/apache-tomcat-11.0.x      (Windows: set CATALINA_HOME=C:\apache-tomcat-11.0.x)
2. $CATALINA_HOME/bin/catalina.sh run                        (Windows: %CATALINA_HOME%\bin\catalina.bat run)
3. In another terminal, in this folder:  sh build.sh         (Windows: build.bat)
4. Open http://localhost:8080/cosmos/

Demos: /hello /welcome /hello.jsp /greet?name=Sita /life /info /status?code=404 /register.html /calc /students /visit /login /dashboard /logout
Login for the session demo: admin / secret (lab only).
