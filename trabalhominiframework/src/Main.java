import br.unipar.frameworks.miniframework.Dispatcher;
import br.unipar.frameworks.miniframework.Request;
import br.unipar.frameworks.miniframework.Response;
import br.com.unipar.frameworks.miniframework.calculadora.SomaCommand;
import br.com.unipar.frameworks.miniframework.calculadora.SubtracaoCommand;
import br.com.unipar.frameworks.miniframework.calculadora.MultiplicacaoCommand;
import br.com.unipar.frameworks.miniframework.calculadora.DivisaoCommand;
import br.com.unipar.frameworks.miniframework.auth.CadastroCommand;
import br.com.unipar.frameworks.miniframework.auth.LoginCommand;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Dispatcher dispatcher = new Dispatcher();


        dispatcher.registerCommand("soma", new SomaCommand());
        dispatcher.registerCommand("subtrair", new SubtracaoCommand());
        dispatcher.registerCommand("multiplicar", new MultiplicacaoCommand());
        dispatcher.registerCommand("dividir", new DivisaoCommand());


        dispatcher.registerCommand("cadastrar", new CadastroCommand());
        dispatcher.registerCommand("login", new LoginCommand());

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- MiniFramework Java ---");
        System.out.println("Comandos disponíveis:");
        System.out.println("  Calculadora: soma <num1> <num2>, subtrair <num1> <num2>, multiplicar <num1> <num2>, dividir <num1> <num2>");
        System.out.println("  Autenticação: cadastrar <usuario> <senha>, login <usuario> <senha>");
        System.out.println("Digite 'sair' para encerrar.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            if ("sair".equalsIgnoreCase(input)) {
                System.out.println("Encerrando aplicação. Até logo!");
                break;
            }

            Request request = Request.fromInput(input);
            Response response = dispatcher.dispatch(request);

            System.out.println(response);
        }

        scanner.close();
    }
}
