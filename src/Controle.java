/**
 * Classe que representa um controle de televisão.
 * Contém características do mundo real nele
 */
public class Controle {
    // propriedades (atributos) do controle
    String cor;
    String modelo;
    int volume;
    boolean ligado;
    double canal;

    /**
     * construtor da classe Controle
     * 
     * @param cor    Cor do controle
     * @param modelo Modelo do controle
     * @param volume Volume inicial do controle
     * @param ligado Estado inicial do controle (ligado/desligado)
     * @param canal  Canal inicial do controle
     */
    public Controle(String cor, String modelo) {
        this.cor = cor;
        this.modelo = modelo;
        this.volume = 10; // volume inicial
        this.ligado = false; // desligado inicialmente
        this.canal = 1.0; // canal inicial
    }

    /**
     * Método para ligar o controle
     */
    public void ligarDesligar() {
        if (!this.ligado) {
            this.ligado = true;
            System.out.println("O controle foi ligado.");
        } else {
            this.ligado = false;
            System.out.println("O controle foi desligado.");
        }
    }

    /**
     * Método para aumentar o volume
     */
    public void aumentarVolume() {
        if (this.ligado && this.volume < 100) {
            this.volume++;
            System.out.println("Volume aumentado para: " + this.volume);
        } else if (!this.ligado) {
            System.out.println("O controle está desligado. Não é possível aumentar o volume.");
        } else {
            System.out.println("Volume já está no máximo.");
        }
    }

    /**
     * Método para diminuir o volume
     */
    public void diminuirVolume() {
        if (this.ligado && this.volume > 0) {
            this.volume--;
            System.out.println("Volume diminuído para: " + this.volume);
        } else if (!this.ligado) {
            System.out.println("O controle está desligado. Não é possível diminuir o volume.");
        } else {
            System.out.println("Volume já está no mínimo.");
        }
    }

    /**
     * Método para mudar o canal
     * 
     * @param novoCanal Novo canal a ser definido
     */
    public void mudarCanal(double novoCanal) {
        if (this.ligado) {
            this.canal = novoCanal;
            System.out.println("Canal alterado para: " + this.canal);
        } else {
            System.out.println("O controle está desligado. Não é possível mudar o canal.");
        }
    }

    public void mostrarStatus() {
        System.out.println("Status do Controle:");
        System.out.println("Cor: " + this.cor);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Volume: " + this.volume);
        System.out.println("Ligado: " + this.ligado);
        System.out.println("Canal: " + this.canal);
    }

    // Getters e Setters 

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public double getCanal() {
        return canal;
    }

    public void setCanal(double canal) {
        this.canal = canal;
    }
}