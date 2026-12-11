package atv.chain.of.responsibility;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class App {
    private static String carregarTextoOuArquivo(String input) {
        Path path = Paths.get(input);
        if (Files.exists(path) && Files.isRegularFile(path)) {
            try {
                return Files.readString(path);
            } catch (IOException e) {
                System.err.println("Erro: Não foi possível ler o arquivo. " + e.getMessage());
            }
        }
        return input;
    }

    public static void main(String[] args) {
       if (args.length == 0) {
            System.out.println("Erro: Nenhum argumento fornecido. Por favor, forneça um texto ou o caminho para um arquivo de texto.");
            return;
        }

        String entrada = String.join(" ", args);
        String conteudo = carregarTextoOuArquivo(entrada);

        // 1. Instancia o primeiro elo
        Processador cadeia = new ProcessadorEspaco();

        // 2. Monta a corrente com encadeamento fluente
        cadeia.setSucessor(new ProcessadorLetraA())
              .setSucessor(new ProcessadorPonto());

        // 3. Executa o processamento caractere a caractere pela corrente
        for (char c : conteudo.toCharArray()) {
            cadeia.processar(c);
        }

        // 4. Imprime as estatisticas percorrendo os elos da corrente
        System.out.println("=== ESTATISTICAS DO TEXTO ===");
        Processador atual = cadeia;
        while (atual != null) {
            System.out.println(atual.getDescricao() + ": " + atual.getContador());
            atual = atual.getSucessor();
        }
    }
}
