Advanced Programming with Java - Programs for Units 1 to 7
(c) 2026 Rabin Mishra, Cosmos College. All rights reserved.

These are the programs from the handwritten notes. The program numbers in the notes
match the file names here.

Units 1-4, 7 : plain Java.  javac X.java ; java X
               (multi-file programs are in their own folder; compile everything in it)
Unit 4 CORBA : needs JDK 8 (idlj, orbd) - see the notes, 4.9
Unit 4 Mail  : needs jakarta.mail + jakarta.activation jars on the classpath
Unit 5       : run setup.sql once, put mysql-connector-j jar in a folder lib/, then
               javac -cp "lib/*" DB.java X.java ; java -cp ".:lib/*" X   (Windows: ".;lib/*")
Unit 6       : one web app. Put the MySQL jar in web/WEB-INF/lib, set CATALINA_HOME,
               run  sh build.sh  and open http://localhost:8080/cosmos/
Unit 7       : Hib/ and Boot1-3/ are parts of Maven projects (hibernate-demo, boot-demo);
               see the notes 7.2 and 7.4 for pom.xml and configuration.
               SpringDi/ needs the Spring Framework jars.
