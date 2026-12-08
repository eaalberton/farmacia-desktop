package br.com.farmacia.dao;

import br.com.farmacia.entity.Produto;
import br.com.farmacia.repository.ProdutoRepository;
import br.com.farmacia.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author bino
 */
public class ProdutoDAO implements ProdutoRepository{

    @Override
    public void salvar(Produto produto) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(produto);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException("Erro ao salvar produto.", e);
        }
    }

    @Override
    public Produto buscarPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Produto.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar produto por ID.", e);
        }
    }
    
}
