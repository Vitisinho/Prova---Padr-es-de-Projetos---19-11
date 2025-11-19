public class RiscoModerado implements EstrategiaRisco {

    @Override
    public double calcularRisco(Cliente c) {
        return (c.investimentos * 0.5) - (c.idade * 0.1) + (c.renda * 0.05);
    }
}
