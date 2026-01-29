package Desafio8;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;
    // Construtor principal //
    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        if (preco >= 0) {
            this.preco = preco;
        } else {
            this.preco = 0;
        }
        if (estoque >= 0) {
            this.estoque = estoque;
        } else {
            this.estoque = 0;
        }
    }
    // Construdor Secundario 1 //
    public Produto(String nome, double preco) {
        this(nome, preco, 0);
    }
    // construtor Secundario 2 //
    public Produto(String nome) {
        this(nome,1.00,0);
    }
    // Getters //
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getEstoque() {
        return estoque;
    }
    // meus dados aqui //
        public void exibirInformacoes(){
            System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + estoque);
        System.out.println("-----------------------");
    }
}
