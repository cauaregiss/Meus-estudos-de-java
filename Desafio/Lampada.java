package Desafio;
public class Lampada {
    private boolean ligada;
    private String tipo;
    private int potencia;
    // consterutor sem argumentos //
    public Lampada() {
        this.tipo = "Led";
        this.potencia = 60;
        this.ligada = false;
        System.out.println("Uma nova lãmpada foi criada com os padrões de fabrica.");
    }
    public boolean isLigada() {
        return ligada;
    }
    public void setLigada(boolean ligada) {
        this.ligada = ligada;
    }
    // Getter e setter de tipo //
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    // Getter e setter de potencia //
    public int getPotencia() {
        return potencia;
    }
    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }
}