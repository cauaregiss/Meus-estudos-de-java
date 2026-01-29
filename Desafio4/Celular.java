package Desafio4;

public class Celular {
    private String modelo;
    private String marca;
    private int armazenamentoGb;
    // Construtor sem argumentos (reintroduzido)
    public Celular() {
        this.modelo = "Padrão";
        this.marca = "Genérica";
        this.armazenamentoGb = 64;
    }
    // Construtor parametrizado
    public Celular(String modelo, String marca, int armazenamentoGb) {
        this.modelo = modelo;
        this.marca = marca;
        this.armazenamentoGb = armazenamentoGb;
    }
    // Getters
    public String getModelo() {
        return modelo;
    }
    public String getMarca() {
        return marca;
    }
    public int getArmazenamentoGb() {
        return armazenamentoGb;
    }
}
