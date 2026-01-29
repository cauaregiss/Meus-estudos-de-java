package Desafio;

public class TesteLampada1 {
    public static void main(String[] args) {
        Lampada lampada = new Lampada();
        System.out.println("Lampada ligada: " + lampada.isLigada());
        System.out.println("Tipo da lampada: " + lampada.getTipo());
        System.out.println("Potencia da lampada: " + lampada.getPotencia());
    }
    
}
