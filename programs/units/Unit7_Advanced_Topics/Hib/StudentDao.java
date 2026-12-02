package cosmos.orm;

import java.util.List;
import java.util.function.Consumer;
import org.hibernate.Session;
import org.hibernate.Transaction;

// Data Access Object: all database work for Student
public class StudentDao {

    // run work in a transaction: commit, or roll back on error
    private void inTx(Consumer<Session> work) {
        try (Session ses = HibernateUtil.factory().openSession()) {
            Transaction tx = ses.beginTransaction();
            try {
                work.accept(ses);
                tx.commit();
            } catch (RuntimeException e) {
                tx.rollback();
                throw e;
            }
        }
    }

    public void save(Student s) {                         // INSERT
        inTx(ses -> ses.persist(s));
    }
    public void updateMarks(int id, int marks) {          // UPDATE (dirty checking)
        inTx(ses -> ses.find(Student.class, id).setMarks(marks));
    }
    public void delete(int id) {                          // DELETE
        inTx(ses -> ses.remove(ses.find(Student.class, id)));
    }
    public Student find(int id) {                         // SELECT by id
        try (Session ses = HibernateUtil.factory().openSession()) {
            return ses.find(Student.class, id);
        }
    }
    public List<Student> findAll() {                      // HQL
        try (Session ses = HibernateUtil.factory().openSession()) {
            return ses.createQuery("from Student order by id", Student.class)
                      .getResultList();
        }
    }
    public List<Student> topStudents(int min) {           // HQL + parameter
        try (Session ses = HibernateUtil.factory().openSession()) {
            return ses.createQuery("from Student s where s.marks >= :min"
                                   + " order by s.marks desc", Student.class)
                      .setParameter("min", min)
                      .getResultList();
        }
    }
}
