package br.com.farmacia.dao;

import br.com.farmacia.entity.Produto;
import br.com.farmacia.util.HibernateUtil;
import java.math.BigDecimal;
import org.hibernate.Session;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 *
 * @author bino
 */
public class ProdutoDAOTest {
    
    @Test
    void deveSalvarProdutoNoBanco() {
        Produto produto = new Produto(
                "Paracetamol",
                "Paracetamol",
                new BigDecimal("15.90"),
                50
        );

        ProdutoDAO produtoDAO = new ProdutoDAO();

        produtoDAO.salvar(produto);

        assertNotNull(produto.getId());

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Produto produtoSalvo = session.find(Produto.class, produto.getId());

            assertNotNull(produtoSalvo);
            assertEquals("Paracetamol", produtoSalvo.getNome());
            assertEquals(0, new BigDecimal("15.90").compareTo(produtoSalvo.getPreco()));
        }
    }
}
