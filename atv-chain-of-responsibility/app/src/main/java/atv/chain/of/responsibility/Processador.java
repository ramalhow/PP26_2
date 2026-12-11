package atv.chain.of.responsibility;

public abstract class Processador {
    private Processador sucessor;
    private int contador = 0;

    public Processador setSucessor(Processador sucessor) {
        this.sucessor = sucessor;
        return sucessor;
    }

    public Processador getSucessor() {
        return sucessor;
    }

    public void processar(char c) {
        if (checarCaractere(c)) {
            contador++;
        }
        if (sucessor != null) {
            sucessor.processar(c);
        }
    }

    public int getContador() {
        return contador;
    }

    protected abstract boolean checarCaractere(char c);
    public abstract String getDescricao();
}