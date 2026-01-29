package Desafio3;

public class TesteCelular4 {
    public static void main(String[] args) {
        Celular c2 = new Celular("Galaxy s23", "Samsung", 256);
        System.out.println("Modelo: " + c2.getModelo());
        System.out.println("Marca:" + c2.getMarca());
        System.out.println("Armazenamento: " + c2.getArmazenamento() + "GB");
    }    
}
