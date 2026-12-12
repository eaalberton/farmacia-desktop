package br.com.farmacia.dao;

import br.com.farmacia.entity.Produto;
import br.com.farmacia.repository.ProdutoRepository;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author bino
 */
@Stateless
public class ProdutoDAO implements ProdutoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void salvar(Produto produto) {
        try {
            entityManager.persist(produto);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar produto.", e);
        }
    }
    
    @Override
    public void atualizar(Produto produto) {
        try {
            entityManager.merge(produto);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar produto.", e);
        }
    }

    @Override
    public Produto buscarPorId(Long id) {
        try {
            return entityManager.find(Produto.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar produto por ID.", e);
        }
    }

    @Override
    public List<Produto> listarTodos() {
        try {
            return entityManager
                    .createQuery("SELECT p FROM Produto p", Produto.class)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar produtos.");
        }
    }
}
