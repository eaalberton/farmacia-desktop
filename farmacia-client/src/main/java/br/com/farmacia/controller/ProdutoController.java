package br.com.farmacia.controller;

import br.com.farmacia.api.dto.ProdutoDTO;
import br.com.farmacia.client.ProdutoFacadeClient;
import br.com.farmacia.view.produto.ProdutoForm;
import br.com.farmacia.view.produto.ProdutoView;
import java.math.BigDecimal;
import javax.naming.NamingException;
import javax.swing.JOptionPane;

/**
 *
 * @author bino
 */
public class ProdutoController {

    private final ProdutoView view;
    private final ProdutoFacadeClient facadeClient;

    public ProdutoController(ProdutoView view) throws NamingException {
        this.view = view;
        this.facadeClient = new ProdutoFacadeClient();

        configurarEventos();
        configurarFechamento();
        carregarProdutos();
    }

    private void configurarEventos() {
        view.getBtnAtualizar().addActionListener(e -> carregarProdutos());
        view.getBtnNovo().addActionListener(e -> abrirFormulario());
    }

    private void carregarProdutos() {
        try {
            var produtos = facadeClient.getFacade().listarTodos();
            view.getTableModel().setProdutos(produtos);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    view,
                    "Erro ao carregar produtos: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void configurarFechamento() {
        view.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                try {
                    facadeClient.close();
                } catch (NamingException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
    
    private void abrirFormulario() {
        ProdutoForm form = new ProdutoForm(view);

        form.getBtnCancelar().addActionListener(e -> form.dispose());

        form.getBtnSalvar().addActionListener(e -> salvarProduto(form));

        form.setVisible(true);
    }
    
    private void salvarProduto(ProdutoForm form) {
        try {
            String nome = form.getNome().trim();
            String principioAtivo = form.getPrincipioAtivo().trim();
            String precoTexto = form.getPreco().trim();
            String quantidadeTexto = form.getQuantidadeEstoque().trim();

            if (nome.isEmpty() || principioAtivo.isEmpty()
                    || precoTexto.isEmpty() || quantidadeTexto.isEmpty()) {
                JOptionPane.showMessageDialog(
                        form,
                        "Preencha todos os campos.",
                        "Validação",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            BigDecimal preco = new BigDecimal(precoTexto);
            Integer quantidade = Integer.valueOf(quantidadeTexto);

            ProdutoDTO produto = new ProdutoDTO(
                    null, nome, principioAtivo, preco, quantidade
            );

            facadeClient.getFacade().salvar(produto);

            form.dispose();
            carregarProdutos();

            JOptionPane.showMessageDialog(
                    view,
                    "Produto cadastrado com sucesso!"
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    form,
                    "Informe um preço e uma quantidade válidos.",
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    form,
                    "Erro ao salvar produto: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
