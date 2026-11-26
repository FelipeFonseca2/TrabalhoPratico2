public class AluguelBasico extends Aluguel {
    private static final int LIMITE_KM_DIA = 100;
    public AluguelBasico(int codigo, String cliente, int qtdDias) {
        super(codigo, cliente, qtdDias);
    }
    @Override
    public int getLimiteKmDia() {
        return LIMITE_KM_DIA;
    }
    @Override
    public boolean possuiSeguro() {
        return false;
    }
}
