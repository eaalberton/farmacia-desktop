package br.com.farmacia.view.produto;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author bino
 */
public class ProdutoView extends JFrame {

    private final ProdutoTableModel tableModel;
    private final JTable tabela;
    private final JButton btnAtualizar;
    private final JButton btnNovo;

    public ProdutoView() {
        super("Farmácia Desktop");

        tableModel = new ProdutoTableModel();
        tabela = new JTable(tableModel);
        btnAtualizar = new JButton("Atualizar");
        btnNovo = new JButton("Novo produto");

        configurarJanela();
    }

    private void configurarJanela() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelBotoes.add(btnNovo);
        painelBotoes.add(btnAtualizar);

        painel.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painel);
    }

    public ProdutoTableModel getTableModel() {
        return tableModel;
    }

    public JButton getBtnAtualizar() {
        return btnAtualizar;
    }
    
    public JButton getBtnNovo() {
        return btnNovo;
    }
}
