package Desafio4;
public class TesteCelular4 {

    public static void main(String[] args) {

        // Agora funciona novamente
        Celular c1 = new Celular();

        Celular c2 = new Celular("iPhone 14", "Apple", 256);

        System.out.println("Celular 1:");
        System.out.println("Modelo: " + c1.getModelo());
        System.out.println("Marca: " + c1.getMarca());
        System.out.println("Armazenamento: " + c1.getArmazenamentoGb() + "GB");
        System.out.println();

        System.out.println("Celular 2:");
        System.out.println("Modelo: " + c2.getModelo());
        System.out.println("Marca: " + c2.getMarca());
        System.out.println("Armazenamento: " + c2.getArmazenamentoGb() + "GB");
    }
}
