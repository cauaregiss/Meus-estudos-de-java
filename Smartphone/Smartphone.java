package Smartphone;

public class Smartphone {
    String marca;
    String modelo;
    int armazenamento;
    //Cosntrudor completo //
    public Smartphone(String marca, String modelo, int armazenamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.armazenamento = armazenamento;
    }
    public Smartphone(String marca, String modelo) {
        this(marca, modelo, 128);
    }
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Armazenamento: " + armazenamento);
        System.out.println("-----------------------");
    }
}