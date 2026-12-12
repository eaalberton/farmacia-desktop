package br.com.farmacia.view.produto;

import br.com.farmacia.api.dto.ProdutoDTO;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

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

    public ProdutoForm(JFrame parent, ProdutoDTO produto) {
        super(parent, produto == null ? "Novo produto" : "Editar produto", true);

        txtNome = new JTextField(20);
        txtPrincipioAtivo = new JTextField(20);
        txtPreco = new JTextField(20);
        txtQuantidadeEstoque = new JTextField(20);

        btnSalvar = new JButton("Salvar");
        btnCancelar = new JButton("Cancelar");

        configurarJanela();
        
        if (produto != null) {
            preencherCampos(produto);
        }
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
    
    private void preencherCampos(ProdutoDTO produto) {
        txtNome.setText(produto.getNome());
        txtPrincipioAtivo.setText(produto.getPrincipioAtivo());
        txtPreco.setText(produto.getPreco().toString());
        txtQuantidadeEstoque.setText(
                produto.getQuantidadeEstoque().toString()
        );
    }
    
    public ProdutoDTO getProdutoDTO(Long id) {
        String nome = txtNome.getText().trim();
        String principioAtivo = txtPrincipioAtivo.getText().trim();
        String precoTexto = txtPreco.getText().trim();
        String quantidadeTexto = txtQuantidadeEstoque.getText().trim();

        if (nome.isEmpty() || principioAtivo.isEmpty()
                || precoTexto.isEmpty() || quantidadeTexto.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }

        try {
            BigDecimal preco = new BigDecimal(precoTexto);
            Integer quantidade = Integer.valueOf(quantidadeTexto);

            return new ProdutoDTO(
                    id, nome, principioAtivo, preco, quantidade
            );

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Informe um preço e uma quantidade válidos."
            );
        }
    }

    public JButton getBtnSalvar() {
        return btnSalvar;
    }

    public JButton getBtnCancelar() {
        return btnCancelar;
    }
}
