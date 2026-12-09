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

    ProdutoDTO buscarPorId(Long id);

    List<ProdutoDTO> listarTodos();

    ProdutoDTO salvar(ProdutoDTO produto);
}
