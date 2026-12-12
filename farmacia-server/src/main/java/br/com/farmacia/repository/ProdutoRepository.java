package br.com.farmacia.repository;

import br.com.farmacia.entity.Produto;
import java.util.List;

/**
 *
 * @author bino
 */
public interface ProdutoRepository {
    
    void salvar(Produto produto);
    
    void atualizar(Produto produto);
    
    Produto buscarPorId(Long id);
    
    List<Produto> listarTodos();
    
}
