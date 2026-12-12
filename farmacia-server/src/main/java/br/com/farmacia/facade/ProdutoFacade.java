package br.com.farmacia.facade;

import br.com.farmacia.api.dto.ProdutoDTO;
import br.com.farmacia.api.remote.ProdutoFacadeRemote;
import br.com.farmacia.entity.Produto;
import br.com.farmacia.service.ProdutoService;
import jakarta.ejb.EJB;
import jakarta.ejb.Remote;
import jakarta.ejb.Stateless;
import java.util.List;

/**
 *
 * @author bino
 */
@Stateless
@Remote(ProdutoFacadeRemote.class)
public class ProdutoFacade implements ProdutoFacadeRemote {
    
    @EJB
    private ProdutoService produtoService;
    
    @Override
    public ProdutoDTO salvar(ProdutoDTO dto) {
        Produto produto = converterParaEntidade(dto);

        produtoService.salvarProduto(produto);

        return converterParaDTO(produto);
    }
    
    @Override
    public ProdutoDTO atualizar(ProdutoDTO dto) {
        Produto produto = converterParaEntidade(dto);

        produtoService.atualizarProduto(produto);

        return converterParaDTO(produto);
    }

    @Override
    public ProdutoDTO buscarPorId(Long id) {
        Produto produto = produtoService.buscarPorId(id);

        if (produto == null) {
            return null;
        }

        return converterParaDTO(produto);
    }

    @Override
    public List<ProdutoDTO> listarTodos() {
        return produtoService.listarTodos()
            .stream()
            .map(this::converterParaDTO)
            .toList();
    }
    
    private Produto converterParaEntidade(ProdutoDTO dto) {
        return new Produto(
            dto.getId(),
            dto.getNome(),
            dto.getPrincipioAtivo(),
            dto.getPreco(),
            dto.getQuantidadeEstoque()
        );
    }
    
    private ProdutoDTO converterParaDTO(Produto produto) {
        return new ProdutoDTO(
            produto.getId(),
            produto.getNome(),
            produto.getPrincipioAtivo(),
            produto.getPreco(),
            produto.getQuantidadeEstoque()
        );
    }

}
