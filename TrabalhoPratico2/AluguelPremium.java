public class AluguelPremium extends Aluguel {
    public AluguelPremium(int codigo, String cliente, int qtdDias) {
        super(codigo, cliente, qtdDias);
    }
    @Override
    public int getLimiteKmDia() {
        return -1;
    }
    @Override
    public boolean possuiSeguro() {
        return true;
    }
}
