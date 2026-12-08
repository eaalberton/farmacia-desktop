package br.com.farmacia.repository;

import br.com.farmacia.entity.Produto;

/**
 *
 * @author bino
 */
public interface ProdutoRepository {
    
    void salvar(Produto produto);
    
    Produto buscarPorId(Long id);
    
}
