# Advanced Programming with Java - Practical Works (JDK 17)

| Folder | Practical | How to run |
|---|---|---|
| p01-basic-application | Basic Java application | javac *.java ; java ResultProcessor |
| p02-oop-library | OOP: Library Management | javac *.java ; java LibraryApp |
| p03-swing-calculator | Swing GUI calculator | javac *.java ; java Calculator  (tests: java CalculatorTest) |
| p04-javafx-taskmanager | JavaFX task manager | needs JavaFX SDK 21 (see .vscode/launch.json) |
| p05-socket-chat | Multi-client chat | java ChatServer  then in other terminals: java ChatClient |
| p06-jdbc-crud | JDBC CRUD | mysql -u root -p < setup.sql ; java -cp ".;lib\mysql-connector-j.jar" StudentManager |
| p08-servlet-jsp-webapp | Servlet + JSP web app | compile into web/WEB-INF/classes, copy web/ to TOMCAT/webapps/p08 |
| p09-concurrency | Multithreading | java BookingSimulation ; java ParallelPrimes |
| p10-hibernate-orm | Hibernate ORM | mvn compile exec:java  (needs MySQL + p06 setup.sql) |
| p11-spring-boot | Spring Boot REST API | mvn spring-boot:run  then open requests.http in VS Code |

The syllabus list has no practical 7, so the original numbers are kept.
Use ":" instead of ";" in -cp on Linux/macOS. The PDF booklet explains every program step by step.
