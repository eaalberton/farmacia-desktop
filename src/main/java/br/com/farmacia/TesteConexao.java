package br.com.farmacia;

import br.com.farmacia.util.HibernateUtil;
import org.hibernate.Session;

/**
 *
 * @author bino
 */
public class TesteConexao {
    public static void main(String[] args) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            session.doWork(connection -> {
                System.out.println("Conexão com PostgreSQL estabelecida!");
                System.out.println("Banco: " + connection.getCatalog());
            });

        } catch (Exception e) {
            System.err.println("Falha na conexão com o banco:");
            e.printStackTrace();
        } finally {
            HibernateUtil.getSessionFactory().close();
        }
    }
}
