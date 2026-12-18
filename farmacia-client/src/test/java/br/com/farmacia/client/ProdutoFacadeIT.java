package br.com.farmacia.client;

import br.com.farmacia.api.dto.ProdutoDTO;
import br.com.farmacia.api.remote.ProdutoFacadeRemote;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author bino
 */
public class ProdutoFacadeIT {

    private ProdutoFacadeClient client;
    private ProdutoFacadeRemote facade;

    @BeforeEach
    void configurar() throws Exception {
        client = new ProdutoFacadeClient();
        facade = client.getFacade();
    }

    @AfterEach
    void encerrar() throws Exception {
        if (client != null) {
            client.close();
        }
    }

    private ProdutoDTO criarProduto() {
        return new ProdutoDTO(
                null,
                "Produto Teste Integracao",
                "Principio Ativo Teste",
                new BigDecimal("15.90"),
                50
        );
    }

    @Test
    void deveSalvarProdutoNoBanco() throws Exception {

        ProdutoDTO produto = criarProduto();

        ProdutoDTO produtoSalvo = facade.salvar(produto);

        assertNotNull(produtoSalvo);
        assertNotNull(produtoSalvo.getId());

        ProdutoDTO encontrado = facade.buscarPorId(produtoSalvo.getId());

        assertNotNull(encontrado);
        assertEquals(produtoSalvo.getId(), encontrado.getId());
        assertEquals(produtoSalvo.getNome(), encontrado.getNome());
        assertEquals(produtoSalvo.getPrincipioAtivo(), encontrado.getPrincipioAtivo());
        assertEquals(0, produtoSalvo.getPreco().compareTo(encontrado.getPreco()));
        assertEquals(produtoSalvo.getQuantidadeEstoque(), encontrado.getQuantidadeEstoque());
    }

    @Test
    void deveAtualizarProdutoNoBanco() throws Exception {

        ProdutoDTO produto = criarProduto();

        ProdutoDTO produtoSalvo = facade.salvar(produto);

        produtoSalvo.setNome("Produto Atualizado");
        produtoSalvo.setPreco(new BigDecimal("25.00"));
        produtoSalvo.setQuantidadeEstoque(45);

        ProdutoDTO produtoAtualizado = facade.atualizar(produtoSalvo);

        assertNotNull(produtoAtualizado);
        assertEquals(produtoSalvo.getId(), produtoAtualizado.getId());

        ProdutoDTO produtoEncontrado =
                facade.buscarPorId(produtoAtualizado.getId());

        assertNotNull(produtoEncontrado);
        assertEquals(produtoSalvo.getNome(), produtoEncontrado.getNome());
        assertEquals(0, produtoSalvo.getPreco()
                .compareTo(produtoEncontrado.getPreco()));
        assertEquals(produtoAtualizado.getQuantidadeEstoque(), produtoEncontrado.getQuantidadeEstoque());
    }

    @Test
    void deveRetornarNullAoBuscarProdutoInexistente() throws Exception {

        ProdutoDTO produtoEncontrado = facade.buscarPorId(-1L);

        assertNull(produtoEncontrado);
    }

    @Test
    void deveListarProdutosDoBanco() throws Exception {

        ProdutoDTO produto = criarProduto();

        ProdutoDTO produtoSalvo = facade.salvar(produto);

        List<ProdutoDTO> produtos = facade.listarTodos();

        assertNotNull(produtos);
        assertFalse(produtos.isEmpty());

        assertTrue(produtos.stream()
                .anyMatch(p -> produtoSalvo.getNome().equals(p.getNome())));
    }
}
