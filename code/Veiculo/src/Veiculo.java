public class Veiculo {
    private String modelo;
    private int ano;
    private int quilometragem;
    private String cor;
    private int quantasPortas;
    private boolean diesel;

    Veiculo(String modelo, int ano, int quilometragem, String cor, int quantasPortas, boolean diesel){
        this.modelo = modelo;
        setAno(ano);
        this.quilometragem = quilometragem;
        this.cor = cor;
        this.quantasPortas = quantasPortas;
        this.diesel = diesel;
    }

    @Override
    public String toString() {
        return "Veiculo de " +
                "modelo '" + modelo + '\'' +
                " cor " + cor +
                ", do ano " + ano +
                ", com quilometragem em " + quilometragem +
                " KM, possui " + quantasPortas +
                " portas e " + (diesel ? "" : "não") + " é a diesel.";
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public int getQuilometragem() {
        return quilometragem;
    }

    public boolean isDiesel() {
        return diesel;
    }

    public int getAno() {
        return ano;
    }

    public int getQuantasPortas() {
        return quantasPortas;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAno(int ano) {
        if (ano > 1900 && ano < 2027) {
            this.ano = ano;
        } else {
            throw new IllegalArgumentException("Ano inválido! Deve ser entre 1901 e 2026");
        }
    }

    public void setQuilometragem(int quilometragem) {
        this.quilometragem = quilometragem;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public void setQuantasPortas(int quantasPortas){
        this.quantasPortas = quantasPortas;
    }

    public void setDiesel(boolean diesel){
        this.diesel = diesel;
    }
}
