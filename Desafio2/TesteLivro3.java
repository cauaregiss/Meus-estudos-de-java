package Desafio2;

public class TesteLivro3 {

    public static void main(String[] args) {

        Livro livro1 = new Livro("Dom Quixote", "Miguel de Cervantes", 50.00);
        Livro livro2 = new Livro("1984", "George Orwell", 45.50);
        System.out.println("Livro 1:");
        System.out.println("Título: " + livro1.getTitulo());
        System.out.println("Autor: " + livro1.getAutor());
        System.out.println("Preço: R$ " + livro1.getPreco());
        System.out.println();
        // livro 2 //
        System.out.println("Livro 2:");
        System.out.println("Título: " + livro2.getTitulo());
        System.out.println("Autor: " + livro2.getAutor());
        System.out.println("Preço: R$ " + livro2.getPreco());
    }
}
