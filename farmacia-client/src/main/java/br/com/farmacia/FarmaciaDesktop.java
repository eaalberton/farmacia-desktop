package br.com.farmacia;

import br.com.farmacia.client.ProdutoFacadeClient;

/**
 *
 * @author bino
 */
public class FarmaciaDesktop {

    public static void main(String[] args) {

        try (ProdutoFacadeClient client = new ProdutoFacadeClient()) {

            var produtos = client.getFacade().listarTodos();

            System.out.println("Conexão remota realizada com sucesso!");
            System.out.println("Produtos encontrados: " + produtos.size());

        } catch (Exception e) {
            System.err.println("Erro ao acessar o EJB remoto:");
            e.printStackTrace();
        }
    }
}
