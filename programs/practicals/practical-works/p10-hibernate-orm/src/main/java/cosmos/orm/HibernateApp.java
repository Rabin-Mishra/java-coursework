package cosmos.orm;

import jakarta.persistence.PersistenceException;

// Practical 10: CRUD with Hibernate ORM (one-to-many: Department -> Students)
public class HibernateApp {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        try {
            // CREATE - cascade saves the students together with their department
            Department it = new Department("BE IT");
            it.addStudent(new Student("Aarav", "aarav@cosmos.edu.np", 78));
            it.addStudent(new Student("Bina", "bina@cosmos.edu.np", 91));
            dao.saveDepartment(it);

            Department ce = new Department("BE Computer");
            ce.addStudent(new Student("Chiran", "chiran@cosmos.edu.np", 64));
            dao.saveDepartment(ce);
            dao.saveDepartment(new Department("BE Software"));

            dao.enroll(new Student("Dipesh", "dipesh@cosmos.edu.np", 85), "BE Software");

            // exception handling: duplicate e-mail breaks the UNIQUE constraint
            try {
                dao.enroll(new Student("Copy", "bina@cosmos.edu.np", 50), "BE IT");
            } catch (PersistenceException e) {
                System.out.println(">> Not enrolled: e-mail already used"
                        + " (transaction rolled back)");
            }

            print("All students", dao);

            // UPDATE
            dao.updateMarks(3, 72);
            dao.transfer(1, "BE Computer");
            System.out.println(">> Chiran's marks updated, Aarav moved to BE Computer");

            // DELETE
            System.out.println(">> Delete #2: " + dao.delete(2)
                    + ",  delete #99: " + dao.delete(99));

            print("After update / transfer / delete", dao);

            System.out.println("\n== BE Computer (by marks) ==");
            dao.findByDepartment("BE Computer").forEach(System.out::println);

            System.out.println("\n== Report ==");
            for (Object[] row : dao.averageByDepartment()) {
                Double avg = (Double) row[2];
                System.out.printf("%-12s students %d, average %s%n", row[0], (Long) row[1],
                        avg == null ? "-" : String.format("%.1f", avg));
            }
        } catch (PersistenceException e) {
            System.out.println("Database problem: " + e.getMessage());
        } finally {
            HibernateUtil.shutdown();
        }
    }

    private static void print(String title, StudentDao dao) {
        System.out.println("\n== " + title + " ==");
        for (Student s : dao.findAll()) {
            System.out.println(s + "  " + s.getDepartment().getName());
        }
    }
}
