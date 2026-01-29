package Desafio7;

public class Cliente {
    private String nome;
    private Endereço endereço;
    public Cliente(String nomeCliente, String ruaCliente, String cidadeCliente) {
        this.nome = nomeCliente;
        this.endereço = new Endereço(ruaCliente, cidadeCliente);
    }
    // getters //
    public String getNome() {
        return nome;
    }
    public Endereço getEndereço() {
        return endereço;
    }
}
