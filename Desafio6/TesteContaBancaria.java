package Desafio6;

public class TesteContaBancaria {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("123-4", 1000.00);
        ContaBancaria conta2 = new ContaBancaria("567-8", -500.00);
        //dados conta 1 //
        System.out.println("Conta 1 - saldo: R$ " + conta1.getSaldo());
        //dados conta 2 //
        System.out.println("Conta 2 - saldo: R$ " + conta2.getSaldo());
    }
}
