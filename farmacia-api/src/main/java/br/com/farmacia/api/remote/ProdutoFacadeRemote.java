package br.com.farmacia.api.remote;

import br.com.farmacia.api.dto.ProdutoDTO;
import jakarta.ejb.Remote;
import java.util.List;

/**
 *
 * @author bino
 */
@Remote
public interface ProdutoFacadeRemote {
    
    ProdutoDTO salvar(ProdutoDTO produto);
    
    ProdutoDTO atualizar(ProdutoDTO produto);

    ProdutoDTO buscarPorId(Long id);

    List<ProdutoDTO> listarTodos();

}
