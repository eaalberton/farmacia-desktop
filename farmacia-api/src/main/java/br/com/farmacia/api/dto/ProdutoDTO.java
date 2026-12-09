package br.com.farmacia.api.dto;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author bino
 */
public class ProdutoDTO implements Serializable {

    private Long id;
    private String nome;
    private String principioAtivo;
    private BigDecimal preco;
    private Integer quantidadeEstoque;

    public ProdutoDTO() {}

    public ProdutoDTO(Long id, String nome, String principioAtivo,
                      BigDecimal preco, Integer quantidadeEstoque) {
        this.id = id;
        this.nome = nome;
        this.principioAtivo = principioAtivo;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPrincipioAtivo() {
        return principioAtivo;
    }

    public void setPrincipioAtivo(String principioAtivo) {
        this.principioAtivo = principioAtivo;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

}
