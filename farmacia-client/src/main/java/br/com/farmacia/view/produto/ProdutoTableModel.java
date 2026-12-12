package br.com.farmacia.view.produto;

import br.com.farmacia.api.dto.ProdutoDTO;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bino
 */
public class ProdutoTableModel extends AbstractTableModel {

    private final String[] colunas = {
        "ID", "Nome", "Princípio ativo", "Preço", "Estoque"
    };

    private List<ProdutoDTO> produtos = new ArrayList<>();

    @Override
    public int getRowCount() {
        return produtos.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ProdutoDTO produto = produtos.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> produto.getId();
            case 1 -> produto.getNome();
            case 2 -> produto.getPrincipioAtivo();
            case 3 -> produto.getPreco();
            case 4 -> produto.getQuantidadeEstoque();
            default -> null;
        };
    }

    public void setProdutos(List<ProdutoDTO> produtos) {
        this.produtos = new ArrayList<>(produtos);
        fireTableDataChanged();
    }
    
    public ProdutoDTO getProduto(int rowIndex) {
        return produtos.get(rowIndex);
    }
}
