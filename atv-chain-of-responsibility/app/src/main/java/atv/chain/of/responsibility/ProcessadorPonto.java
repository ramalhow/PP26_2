package atv.chain.of.responsibility;

public class ProcessadorPonto extends Processador {
    @Override
    protected boolean checarCaractere(char c) {
        return c == '.';
    }

    @Override
    public String getDescricao() {
        return "c) Numero de pontos";
    }
}