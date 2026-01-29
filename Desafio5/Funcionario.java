package Desafio5;

public class Funcionario {
    private String nome;
    private String cargo;
    private double salario;
    public Funcionario(String nome) {
        this(nome, "Estagiário", 1500.00);
    }
    // construtor 2: nome e cargo //
    public Funcionario(String nome, String cargo) {
        this(nome, cargo, 3000.00);
    }
    // construtor 3: nome, cargo e salario //
    public Funcionario(String nome, String cargo, double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }
    // Getters //
    public String getNome(){
        return nome;
    }
    public String getCargo() {
        return cargo;
    }
    public double getSalario() {
        return salario;
    }
}
