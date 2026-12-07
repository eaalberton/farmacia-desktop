package br.com.farmacia.util;

import br.com.farmacia.entity.Produto;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author bino
 */
public class HibernateUtil {
    
    private static final SessionFactory SESSION_FACTORY =
            new Configuration()
            .configure()
            .addAnnotatedClass(Produto.class)
            .buildSessionFactory();

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }
}
