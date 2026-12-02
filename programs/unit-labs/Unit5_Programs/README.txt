Unit 5 programs - run order
1. mysql -u root -p < setup.sql      (database cosmos, user student/java123, account table)
2. mysql -u root -p < users.sql      (login demo table)
3. CreateTable -> StatementDemo -> ResultSetDemo -> ScrollDemo -> CrudDemo -> BatchDemo ...
4. mysql -u root -p < proc.sql       (before CallDemo)

Compile:  javac -cp "lib/*" DB.java <Program>.java
Run:      java -cp ".:lib/*" <Program>        (Windows: ".;lib/*")
