package Desafio10;

public class LampadaInteligente {
    private int id;
    private boolean ligada;
    private int intensidade;
    // construdor //
    public LampadaInteligente(int id) {
        this.id = id;
        this.ligada = false;
        this.intensidade = 50;
    }
    //getters //
    public int getId() {
        return id;
    }
    public boolean isLigada() {
        return ligada;
    }
    public int getIntensidade() {
        return intensidade;
    }
    // metodos de ação //
    public void ligar() {
        ligada = true;
    }
    public void desligar() {
        ligada = false;
    }
    // setters //
    public void setIntensidade(int novaIntensidade) {
       if (novaIntensidade < 0) {
        intensidade = 0;
       } else if (novaIntensidade > 100) {
        intensidade = 100;
         } else {
        intensidade = novaIntensidade;
       }
    }
}
