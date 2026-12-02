package cosmos.orm;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// ONE SessionFactory for the whole application (Singleton, 7.6)
public final class HibernateUtil {
    private static final SessionFactory FACTORY =
        new Configuration()
            .configure()                    // reads hibernate.cfg.xml
            .buildSessionFactory();         // expensive: do it once

    private HibernateUtil() { }             // no objects
    public static SessionFactory factory() { return FACTORY; }
    public static void shutdown() { FACTORY.close(); }
}
