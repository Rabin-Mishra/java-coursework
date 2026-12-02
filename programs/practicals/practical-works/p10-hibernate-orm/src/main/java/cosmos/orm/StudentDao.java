package cosmos.orm;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import org.hibernate.Session;
import org.hibernate.Transaction;

// All database work. Notice: NO SQL strings - only objects and HQL.
public class StudentDao {

    // run work inside a transaction: commit if it succeeds, roll back if anything fails
    private <T> T inTransaction(Function<Session, T> work) {
        try (Session session = HibernateUtil.factory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                T result = work.apply(session);
                tx.commit();
                return result;
            } catch (RuntimeException e) {
                tx.rollback();
                throw e;
            }
        }
    }

    private void run(Consumer<Session> work) {
        inTransaction(s -> { work.accept(s); return null; });
    }

    // CREATE: saving the department also saves its students (cascade)
    public void saveDepartment(Department d) {
        run(s -> s.persist(d));
    }

    public void enroll(Student st, String deptName) {
        run(s -> {
            Department d = s.createQuery("from Department where name = :n", Department.class)
                    .setParameter("n", deptName).getSingleResult();
            d.addStudent(st);
            s.persist(st);
        });
    }

    // READ: JOIN FETCH loads each student's department in the SAME query
    public List<Student> findAll() {
        return inTransaction(s -> s.createQuery(
                "from Student st join fetch st.department order by st.id", Student.class)
                .getResultList());
    }

    public List<Student> findByDepartment(String deptName) {
        return inTransaction(s -> s.createQuery(
                "from Student st where st.department.name = :n order by st.marks desc",
                Student.class)
                .setParameter("n", deptName).getResultList());
    }

    public List<Object[]> averageByDepartment() {
        return inTransaction(s -> s.createQuery(
                "select d.name, count(st), avg(st.marks) from Department d left join d.students st"
              + " group by d.name order by d.name", Object[].class).getResultList());
    }

    // UPDATE: change the object - Hibernate writes the UPDATE at commit ("dirty checking")
    public boolean updateMarks(long id, int marks) {
        return inTransaction(s -> {
            Student st = s.find(Student.class, id);
            if (st == null) return false;
            st.setMarks(marks);
            return true;
        });
    }

    public void transfer(long studentId, String newDept) {
        run(s -> {
            Student st = s.find(Student.class, studentId);
            Department to = s.createQuery("from Department where name = :n", Department.class)
                    .setParameter("n", newDept).getSingleResult();
            st.getDepartment().getStudents().remove(st);
            to.addStudent(st);
        });
    }

    // DELETE
    public boolean delete(long id) {
        return inTransaction(s -> {
            Student st = s.find(Student.class, id);
            if (st == null) return false;
            st.getDepartment().getStudents().remove(st);   // keep the object graph correct
            s.remove(st);                                   // DELETE FROM hb_student ...
            return true;
        });
    }
}
