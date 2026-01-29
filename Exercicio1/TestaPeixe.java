package Exercicio1;

public class TestaPeixe { 
    public static void main (String[] args) {
        // Primeiro peixe aqui //
        Peixe peixe1 = new Peixe();
        peixe1.nomePopular = "Espada";
        peixe1.nomeCientifico = "Xiphophorus helleri";
        peixe1.familia = "Poeciliidae";
        peixe1.origem = "América Central";
        peixe1.comprimento = 13;
        // segundo peixe bonito aqui //
        Peixe peixe2 = new Peixe("Beijador", "Helostoma temminckii", "Anabantidae", "Java e Tailandia", 30);       
    // dados do primeiro peixe aqui 1 //
    System.out.println("Dados do primeiro peixe: ");
    System.out.println("Nome Popular: " + peixe1.nomePopular);
    System.out.println("Nome Científico: " + peixe1.nomeCientifico);
    System.out.println("Família: " + peixe1.familia);
    System.out.println("Origem: " + peixe1.origem);
    System.out.println("Comprimento: " + peixe1.comprimento );
    System.out.println();
    // O segundo peixe aqui 2 //
    System.out.println("Dados do segundo peixe: ");
    System.out.println("Nome Popular: " + peixe2.nomePopular);
    System.out.println("Nome Científico: " + peixe2.nomeCientifico);
    System.out.println("Família: " + peixe2.familia);
    System.out.println("Origem: " + peixe2.origem);
    System.out.println("Comprimento: " + peixe2.comprimento );
    }
}