public class Main {
    public static void main(String[] args) {

        Cliente joao = new Cliente(5000, 20000, 30);

        CalculadoraRisco calc = new CalculadoraRisco();

        System.out.println("Risco Agressivo");
        calc.setEstrategia(new RiscoAgressivo());
        System.out.println("Resultado: " + calc.calcular(joao));

        System.out.println("\nRisco Moderado");
        calc.setEstrategia(new RiscoModerado());
        System.out.println("Resultado: " + calc.calcular(joao));

        System.out.println("\nRisco Conservador");
        calc.setEstrategia(new RiscoConservador());
        System.out.println("Resultado: " + calc.calcular(joao));
    }
}
