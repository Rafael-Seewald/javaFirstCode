public class Moto extends Veiculo{
    private int cilindradas;

    public Moto(String modelo, int ano,int quilometragem, String cor, int cilindradas){
        super(modelo, ano, quilometragem, cor, 0, false);
        this.cilindradas = Math.max(cilindradas, 50);
    }
}