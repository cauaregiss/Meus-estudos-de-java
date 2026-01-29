package Desafio2;

public class Livro {
    private String titulo;
    private String autor;
    private double preco;
    // construdor parametrizado //
    public Livro(String pTitulo, String pAutor, double pPreco) {
        this.titulo = pTitulo;
        this.autor = pAutor;
        this.preco = pPreco;
    }
    // getters //
    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public double getPreco() {
        return preco;
    }
}
