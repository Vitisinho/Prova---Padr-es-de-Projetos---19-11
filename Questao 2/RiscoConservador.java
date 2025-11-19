public class RiscoConservador implements EstrategiaRisco {

    @Override
    public double calcularRisco(Cliente c) {
        return (c.investimentos * 0.2) + (c.renda * 0.02);
    }
}
