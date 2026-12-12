package br.com.farmacia.controller;

import br.com.farmacia.api.dto.ProdutoDTO;
import br.com.farmacia.client.ProdutoFacadeClient;
import br.com.farmacia.view.produto.ProdutoForm;
import br.com.farmacia.view.produto.ProdutoView;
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
        view.getBtnEditar().addActionListener(e -> editarProduto());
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
        ProdutoForm form = new ProdutoForm(view, null);

        form.getBtnCancelar().addActionListener(e -> form.dispose());

        form.getBtnSalvar().addActionListener(e -> salvarProduto(form));

        form.setVisible(true);
    }
    
    private void salvarProduto(ProdutoForm form) {
        try {
            ProdutoDTO produto = form.getProdutoDTO(null);

            facadeClient.getFacade().salvar(produto);

            form.dispose();
            carregarProdutos();

            JOptionPane.showMessageDialog(
                    view,
                    "Produto cadastrado com sucesso!"
            );

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    form,
                    e.getMessage(),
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
    
    private void atualizarProduto(ProdutoForm form, ProdutoDTO produtoOriginal) {
        try {
            ProdutoDTO produtoAtualizado = form.getProdutoDTO(
                    produtoOriginal.getId()
            );

            facadeClient.getFacade().atualizar(produtoAtualizado);

            form.dispose();
            carregarProdutos();

            JOptionPane.showMessageDialog(
                    view,
                    "Produto atualizado com sucesso!"
            );

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    form,
                    e.getMessage(),
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    form,
                    "Erro ao atualizar produto: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void editarProduto() {
        int linhaSelecionada = view.getTabela().getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(
                    view,
                    "Selecione um produto para editar.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int indiceModelo = view.getTabela()
                .convertRowIndexToModel(linhaSelecionada);

        ProdutoDTO produto = view.getTableModel().getProduto(indiceModelo);

        ProdutoForm form = new ProdutoForm(view, produto);

        form.getBtnCancelar().addActionListener(e -> form.dispose());

        form.getBtnSalvar().addActionListener(
                e -> atualizarProduto(form, produto)
        );

        form.setVisible(true);
    }
}
