package Desafio10;

public class TestePrototipo {
    public static void main(String[] args) {
        // testando a lampada //
        LampadaInteligente lampada = new LampadaInteligente(101);
        lampada.setIntensidade(200); // valor invalido //
        System.out.println("Intensidade da lâmpada: " + lampada.getIntensidade());

        lampada.ligar();
        System.out.println("Lâmpada ligada? " + lampada.isLigada());
        System.out.println("---------------------------");

        // testando a camera //
        CameraSegurança camera = new CameraSegurança(202, "1080p");
        camera.iniciarGravacao();
        System.out.println("Câmera gravando? " + camera.isGravando());
        System.out.println("Resolução da câmera: " + camera.getResolucao());
    }
}
