package Desafio6;

public class ContaBancaria {
    private String numeroConta;
    private double saldo;
    public ContaBancaria(String numeroconta, double saldoIncial) {
        this.numeroConta = numeroconta;
        if (saldoIncial >= 0) {
            this.saldo = saldoIncial;
        } else {
            System.out.println("Erro: Saldo inicial não pode ser negativo. Conta criada com saldo 0.");
            this.saldo = 0;
        }
    }
    // Getters //
    public double getSaldo() {
        return saldo;
    }
    public String getNumeroConta() {
        return numeroConta;
    }
}
