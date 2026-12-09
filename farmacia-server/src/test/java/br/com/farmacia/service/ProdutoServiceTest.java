package br.com.farmacia.service;

import br.com.farmacia.entity.Produto;
import br.com.farmacia.repository.ProdutoRepository;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 *
 * @author bino
 */
@ExtendWith(MockitoExtension.class)
public class ProdutoServiceTest {
    
    @Mock
    private ProdutoRepository produtoRepository;
    
    @InjectMocks
    private ProdutoService produtoService;
    
    @Test
    void deveSalvarProduto() {
        
        Produto produto = criarProdutoValido();
        
        produtoService.salvarProduto(produto);
        
        verify(produtoRepository).salvar(produto);
    }
    
    @Test
    void deveRejeitarProdutoSemNome() {
        Produto produto = criarProdutoValido();
        produto.setNome("");

        assertThrows(
            IllegalArgumentException.class,
            () -> produtoService.salvarProduto(produto)
        );
    }
    
    @Test
    void deveRejeitarProdutoSemPrincipioAtivo() {
        Produto produto = criarProdutoValido();
        produto.setPrincipioAtivo("");

        assertThrows(
            IllegalArgumentException.class,
            () -> produtoService.salvarProduto(produto)
        );
    }
    
    @Test
    void deveRejeitarProdutoComPrecoZerado() {
        Produto produto = criarProdutoValido();
        produto.setPreco(BigDecimal.ZERO);

        assertThrows(
            IllegalArgumentException.class,
            () -> produtoService.salvarProduto(produto)
        );
    }
    
    @Test
    void deveRejeitarProdutoComPrecoNegativo() {
        Produto produto = criarProdutoValido();
        produto.setPreco(new BigDecimal("-12.00"));

        assertThrows(
            IllegalArgumentException.class,
            () -> produtoService.salvarProduto(produto)
        );
    }
    
    @Test
    void deveRejeitarProdutoComQuantidadeEstoqueNegativo() {
        Produto produto = criarProdutoValido();
        produto.setQuantidadeEstoque(-5);

        assertThrows(
            IllegalArgumentException.class,
            () -> produtoService.salvarProduto(produto)
        );
    }
    
    @Test
    void deveBuscarProdutoPorId() {
        Produto produto = criarProdutoValido();

        when(produtoRepository.buscarPorId(1L)).thenReturn(produto);

        Produto resultado = produtoService.buscarPorId(1L);

        assertSame(produto, resultado);
    }

    @Test
    void deveListarTodosOsProdutos() {
        List<Produto> produtos = List.of(
            criarProdutoValido(),
            new Produto("Paracetamol", "Paracetamol", new BigDecimal("15.90"), 50)
        );

        when(produtoRepository.listarTodos()).thenReturn(produtos);

        List<Produto> resultado = produtoService.listarTodos();

        assertEquals(produtos, resultado);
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
