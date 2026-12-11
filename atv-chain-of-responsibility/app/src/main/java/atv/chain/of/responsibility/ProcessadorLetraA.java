package atv.chain.of.responsibility;

public class ProcessadorLetraA extends Processador {
    @Override
    protected boolean checarCaractere(char c) {
        return c == 'a' || c == 'A';
    }

    @Override
    public String getDescricao() {
        return "b) Numero de letras 'a'";
    }
}