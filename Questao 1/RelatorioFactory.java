public abstract class RelatorioFactory {

    public abstract Relatorio criarRelatorio();

    public void processarRelatorio() {
        Relatorio r = criarRelatorio();
        r.preparar();
        r.gerar();
    }
}
