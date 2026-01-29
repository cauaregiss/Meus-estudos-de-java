package Desafio10;

public class CameraSegurança {
    private int id;
    private boolean gravando;
    private String resolucao;
    // construtor //
    public CameraSegurança(int id, String resolucao) {
        this.id = id;
        this.resolucao = resolucao;
        this.gravando = false;
    }
    //getters //
    public int getId() {
        return id;
    }
    public boolean isGravando() {
        return gravando;
    }
    public String getResolucao() {
        return resolucao;
    }
    // metodos de ação //
    public void iniciarGravacao() {
        gravando = true;
    }
    public void pararGravacao() {
        gravando = false;
    }
}
