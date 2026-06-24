public class Carro extends Veiculo{
    private boolean possuiArCondicionado;

    public Carro(boolean possuiArCondicionado, String modelo, int ano, int quilometragem, String cor,
                    int quantasPortas, boolean diesel){
        super(modelo, ano, quilometragem, cor, quantasPortas, diesel);
    }
}
