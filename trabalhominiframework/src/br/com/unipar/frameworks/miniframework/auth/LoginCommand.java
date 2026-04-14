package br.com.unipar.frameworks.miniframework.auth;

import br.unipar.frameworks.miniframework.CommandHandler;
import br.unipar.frameworks.miniframework.Request;
import br.unipar.frameworks.miniframework.Response;
import br.unipar.frameworks.miniframework.util.PersistenceUtil;

import java.util.Map;

public class LoginCommand implements CommandHandler {
    private static final String DB_FILE = "users_db.txt";

    @Override
    public Response handle(Request request) {
        if (request.getArgs().size() < 2) {
            return Response.badRequest("Uso: login <usuario> <senha>");
        }
        String usuario = request.getArgs().get(0);
        String senha = request.getArgs().get(1);

        Map<String, String> users = PersistenceUtil.loadMap(DB_FILE);

        if (!users.containsKey(usuario)) {
            return Response.error("Usuário \'" + usuario + "\' não encontrado.");
        }
        if (users.get(usuario).equals(senha)) {
            return Response.ok("Login bem-sucedido! Bem-vindo, " + usuario + ".");
        }
        return Response.error("Senha incorreta.");
    }
}
