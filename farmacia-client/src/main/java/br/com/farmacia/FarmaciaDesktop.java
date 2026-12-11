package br.com.farmacia;

import br.com.farmacia.controller.ProdutoController;
import br.com.farmacia.view.produto.ProdutoView;
import javax.swing.SwingUtilities;

/**
 *
 * @author bino
 */
public class FarmaciaDesktop {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            try {
                ProdutoView view = new ProdutoView();

                new ProdutoController(view);

                view.setVisible(true);

            } catch (Exception e) {
                System.err.println("Erro ao iniciar a aplicação:");
                e.printStackTrace();
            }
        });
    }
}
