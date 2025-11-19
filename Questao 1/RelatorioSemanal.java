public class RelatorioSemanal implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando dados semanais: agregando últimas 7 dias e calculando tendências");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando relatório semanal em formato XLSX");
    }
}
