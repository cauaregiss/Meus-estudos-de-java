package Desafio8;

public class TesteProduto10 {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3500.00, 10);
        Produto p2 = new Produto("Mouse", 150.00);
        Produto p3 = new Produto("Cabo USB");
        Produto p4 = new Produto("Produto Invalido", -200.00, -5);

        p1.exibirInformacoes();
        p2.exibirInformacoes();
        p3.exibirInformacoes();
        p4.exibirInformacoes();
    }
}
