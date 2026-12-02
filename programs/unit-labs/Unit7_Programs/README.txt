Unit 7 - Advanced Topics in Java

Requirements: JDK 21 or 25 (17 works except VirtualThreadDemo), Apache Maven 3.9+, MySQL with the Unit 5 cosmos database.

hibernate-demo/   7.1-7.2  cd hibernate-demo ; mvn -q compile exec:java
framework-basics/ 7.3      javac DiDemo.java ; java DiDemo
boot-demo/        7.4      cd boot-demo ; mvn spring-boot:run   (port 8081)  then curl localhost:8081/hello?name=Sita
concurrency/      7.5      javac X.java ; java X   (ThreadDemo StateDemo PriorityDemo RaceDemo ProducerConsumer ExecutorDemo VirtualThreadDemo)
patterns/         7.6      javac X.java ; java X   (SingletonDemo FactoryDemo AbstractFactoryDemo [dark])

The first Maven build downloads dependencies from the internet into ~/.m2 (needs internet once).
