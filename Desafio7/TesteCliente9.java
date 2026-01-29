package Desafio7;

public class TesteCliente9 {
    public static void main(String[] args) {
        Cliente cliente = new Cliente ("Joao silva", "Rua das flores, 123", "São Paulo");
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("Rua: " + cliente.getEndereço().getRua());
        System.out.println("Cidade: " + cliente.getEndereço().getCidade());
    }
}
