package br.com.unipar.frameworks.miniframework.auth;

import br.unipar.frameworks.miniframework.CommandHandler;
import br.unipar.frameworks.miniframework.Request;
import br.unipar.frameworks.miniframework.Response;
import br.unipar.frameworks.miniframework.util.PersistenceUtil;

import java.util.Map;

public class CadastroCommand implements CommandHandler {
    private static final String DB_FILE = "users_db.txt"; // Usando .txt para simplificar a persistência de Map<String, String>

    @Override
    public Response handle(Request request) {
        if (request.getArgs().size() < 2) {
            return Response.badRequest("Uso: cadastrar <usuario> <senha>");
        }
        String usuario = request.getArgs().get(0);
        String senha = request.getArgs().get(1);

        Map<String, String> users = PersistenceUtil.loadMap(DB_FILE);

        if (users.containsKey(usuario)) {
            return Response.error("Usuário \'" + usuario + "\' já existe.");
        }
        users.put(usuario, senha);
        PersistenceUtil.saveMap(DB_FILE, users);
        return Response.ok("Usuário \'" + usuario + "\' cadastrado com sucesso!");
    }
}
