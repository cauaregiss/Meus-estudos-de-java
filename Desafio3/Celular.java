package Desafio3;

public class Celular {
    private String modelo;
    private String marca;
    private int armazenamento;
    public Celular(String modelo, String marca, int armazenamento) {
        this.modelo = modelo;
        this.marca = marca;
        this.armazenamento = armazenamento;
    }
    //getters //
    public String getModelo() {
        return modelo;
    }
    public String getMarca() {
        return marca;
    }
    public int getArmazenamento() {
        return armazenamento;
    }
    
}
