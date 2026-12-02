package cosmos.orm;

public class HibernateDemo {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        dao.save(new Student("Aarav", "BE IT", 78));             // C
        dao.save(new Student("Bina", "BE Computer", 91));
        dao.save(new Student("Chiran", "BE Software", 64));

        System.out.println("Found : " + dao.find(1));            // R
        dao.updateMarks(3, 70);                                  // U
        dao.delete(2);                                           // D

        System.out.println("-- all students --");
        dao.findAll().forEach(System.out::println);
        System.out.println("-- marks >= 70 (HQL) --");
        dao.topStudents(70).forEach(System.out::println);
        HibernateUtil.shutdown();
    }
}
