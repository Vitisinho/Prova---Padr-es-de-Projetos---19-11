public class RelatorioEmergencial implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Coletando dados críticos: alarmes e falhas");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando relatório emergencial com prioridade máxima");
    }
}
