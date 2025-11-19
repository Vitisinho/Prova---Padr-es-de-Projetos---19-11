public class RelatorioDiario implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando dados diários: últimas 24h");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando relatório diário em formato PDF");
    }
}
