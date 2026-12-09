package br.com.farmacia.dao;

import br.com.farmacia.entity.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

/**
 *
 * @author bino
 */
@ExtendWith(MockitoExtension.class)
class ProdutoDAOTest {

    @Mock
    private EntityManager entityManager;

    @InjectMocks
    private ProdutoDAO produtoDAO;

    @Test
    void deveSalvarProduto() {
        Produto produto = criarProdutoValido();

        produtoDAO.salvar(produto);

        verify(entityManager).persist(produto);
    }

    @Test
    void deveBuscarProdutoPorId() {
        Produto produto = criarProdutoValido();

        when(entityManager.find(Produto.class, 1L))
            .thenReturn(produto);

        Produto resultado = produtoDAO.buscarPorId(1L);

        assertEquals(produto, resultado);
        verify(entityManager).find(Produto.class, 1L);
    }
    
    @Test
    void deveListarTodosOsProdutos() {
        TypedQuery<Produto> query = mock(TypedQuery.class);

        List<Produto> produtos = List.of(
            criarProdutoValido(),
            new Produto(
                "Paracetamol",
                "Paracetamol",
                new BigDecimal("15.90"),
                50
            )
        );

        when(entityManager.createQuery(
            "SELECT p FROM Produto p",
            Produto.class
        )).thenReturn(query);

        when(query.getResultList()).thenReturn(produtos);

        List<Produto> resultado = produtoDAO.listarTodos();

        assertEquals(produtos, resultado);
        verify(query).getResultList();
    }
    
    private Produto criarProdutoValido() {
        return new Produto(
            "Dipirona",
            "Dipirona Sódica",
            new BigDecimal("12.50"),
            100
        );
    }
}
