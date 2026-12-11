package atv.chain.of.responsibility;

public class ProcessadorEspaco extends Processador {
    @Override
    protected boolean checarCaractere(char c) {
        return c == ' ';
    }

    @Override
    public String getDescricao() {
        return "a) Numero de espacos encontrados";
    }
}