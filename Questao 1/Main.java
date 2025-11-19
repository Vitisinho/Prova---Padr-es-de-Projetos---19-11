public class Main {
    public static void main(String[] args) {

        RelatorioFactory diaria = new RelatorioDiarioFactory();
        RelatorioFactory semanal = new RelatorioSemanalFactory();
        RelatorioFactory emergencial = new RelatorioEmergencialFactory();

        System.out.println("Gerando Relatório Diário");
        diaria.processarRelatorio();

        System.out.println("\nGerando Relatório Semanal");
        semanal.processarRelatorio();

        System.out.println("\nGerando Relatório Emergencial");
        emergencial.processarRelatorio();
    }
}
