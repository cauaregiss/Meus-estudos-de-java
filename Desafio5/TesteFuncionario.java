package Desafio5;
public class TesteFuncionario {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("Carlos");
        Funcionario f2 = new Funcionario("Ana", "Analista");
        Funcionario f3 = new Funcionario("Marcos", "Gerente", 8500.00);
        // dados funcionario 1 //
        System.out.println("Funcionario 1: ");
        System.out.println("Nome: " + f1.getNome());
        System.out.println("Cargo: " + f1.getCargo());
        System.out.println("Salário: R$" + f1.getSalario());
        System.out.println();
        // dados funcionario 2 //
        System.out.println("Funcionario 2: ");
        System.out.println("Nome: " + f2.getNome());
        System.out.println("Cargo: " + f2.getCargo());
        System.out.println("Salario: " + f2.getSalario());
        System.out.println();
        // dados funcionario 3 //
        System.out.println("Funcionario 3: ");
        System.out.println("Nome: " + f3.getNome());
        System.out.println("Cargo: " + f3.getCargo());
        System.out.println("Salario: " + f3.getSalario());
    }
}