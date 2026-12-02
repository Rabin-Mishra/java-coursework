package cosmos.orm;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// ONE SessionFactory for the whole program (it is expensive to build)
public final class HibernateUtil {
    private static final SessionFactory FACTORY = new Configuration()
            .configure()                          // reads src/main/resources/hibernate.cfg.xml
            .buildSessionFactory();

    private HibernateUtil() { }

    public static SessionFactory factory() { return FACTORY; }

    public static void shutdown()          { FACTORY.close(); }
}
