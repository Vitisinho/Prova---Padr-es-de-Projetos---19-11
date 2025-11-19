public class RiscoAgressivo implements EstrategiaRisco {

    @Override
    public double calcularRisco(Cliente c) {
        return (c.investimentos * 0.8) - (c.idade * 0.2);
    }
}
