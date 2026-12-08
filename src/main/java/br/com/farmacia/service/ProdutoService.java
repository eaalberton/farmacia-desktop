package br.com.farmacia.service;

import br.com.farmacia.entity.Produto;
import br.com.farmacia.repository.ProdutoRepository;
import java.math.BigDecimal;

/**
 *
 * @author bino
 */
public class ProdutoService {
    
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    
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
    
}
