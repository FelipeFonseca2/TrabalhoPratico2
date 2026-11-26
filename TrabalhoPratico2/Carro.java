public class Carro extends Veiculo implements Avaliavel {
    private int qtdPortas;
    private Avaliacoes avaliacoes;
    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, int qtdPortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem);
        this.qtdPortas = qtdPortas;
        this.avaliacoes = new Avaliacoes();
    }
    public int getQtdPortas() { return qtdPortas; }
    @Override
    public void avaliar(int nota) {
        if (avaliacoes.adicionar(nota)) {
            System.out.println("Carro " + getPlaca() + " avaliado com nota " + nota + ".");
        }
    }
    @Override
    protected String detalhesEspecificos() {
        return "Portas: " + qtdPortas + " | " + avaliacoes;
    }
}
