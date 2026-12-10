package br.com.farmacia.client;

import br.com.farmacia.api.remote.ProdutoFacadeRemote;
import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 *
 * @author bino
 */
public class ProdutoFacadeClient implements AutoCloseable {

    private static final String JNDI_NAME =
            "farmacia-ear-1.0-SNAPSHOT/"
            + "br.com.farmacia-farmacia-server-1.0-SNAPSHOT/"
            + "ProdutoFacade!br.com.farmacia.api.remote.ProdutoFacadeRemote";

    private final InitialContext context;
    private final ProdutoFacadeRemote facade;

    public ProdutoFacadeClient() throws NamingException {
        context = new InitialContext();
        facade = (ProdutoFacadeRemote) context.lookup(JNDI_NAME);
    }

    public ProdutoFacadeRemote getFacade() {
        return facade;
    }

    @Override
    public void close() throws NamingException {
        context.close();
    }
}
