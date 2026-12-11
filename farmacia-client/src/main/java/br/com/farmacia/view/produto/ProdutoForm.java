package br.com.farmacia.view.produto;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author bino
 */
public class ProdutoForm extends JDialog {

    private final JTextField txtNome;
    private final JTextField txtPrincipioAtivo;
    private final JTextField txtPreco;
    private final JTextField txtQuantidadeEstoque;

    private final JButton btnSalvar;
    private final JButton btnCancelar;

    public ProdutoForm(JFrame parent) {
        super(parent, "Novo produto", true);

        txtNome = new JTextField(20);
        txtPrincipioAtivo = new JTextField(20);
        txtPreco = new JTextField(20);
        txtQuantidadeEstoque = new JTextField(20);

        btnSalvar = new JButton("Salvar");
        btnCancelar = new JButton("Cancelar");

        configurarJanela();
    }

    private void configurarJanela() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel painelCampos = new JPanel(new GridLayout(4, 2, 8, 8));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Princípio ativo:"));
        painelCampos.add(txtPrincipioAtivo);

        painelCampos.add(new JLabel("Preço:"));
        painelCampos.add(txtPreco);

        painelCampos.add(new JLabel("Quantidade em estoque:"));
        painelCampos.add(txtQuantidadeEstoque);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelBotoes.add(btnCancelar);
        painelBotoes.add(btnSalvar);

        setLayout(new BorderLayout());
        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(getParent());
    }

    public String getNome() {
        return txtNome.getText();
    }

    public String getPrincipioAtivo() {
        return txtPrincipioAtivo.getText();
    }

    public String getPreco() {
        return txtPreco.getText();
    }

    public String getQuantidadeEstoque() {
        return txtQuantidadeEstoque.getText();
    }

    public JButton getBtnSalvar() {
        return btnSalvar;
    }

    public JButton getBtnCancelar() {
        return btnCancelar;
    }
}
