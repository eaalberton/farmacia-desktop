package br.com.farmacia.service;

import br.com.farmacia.entity.Produto;
import br.com.farmacia.repository.ProdutoRepository;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author bino
 */
@Stateless
public class ProdutoService {

    @EJB
    private ProdutoRepository produtoRepository;

    public void salvarProduto(Produto produto) {

        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }

        if (produto.getPrincipioAtivo() == null || produto.getPrincipioAtivo().isBlank()) {
            throw new IllegalArgumentException("O princípio ativo é obrigatório.");
        }

        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }

        if (produto.getQuantidadeEstoque() == null || produto.getQuantidadeEstoque() < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
        }

        produtoRepository.salvar(produto);
    }
    
    public Produto buscarPorId(Long id) {
        return produtoRepository.buscarPorId(id);
    }
    
    public List<Produto> listarTodos() {
        return produtoRepository.listarTodos();
    }
}