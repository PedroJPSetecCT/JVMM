package modelo;

import enums.Mamifero;

public class Jogador {
    private String nome;
    private Mamifero tipo;
    private int energia;
    private int posicao;
    
    public Jogador(String nome, Mamifero tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.energia = 5; // Energia inicial conforme MVP 1
        this.posicao = 0; // Começa na posição inicial do tabuleiro
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public Mamifero getTipo() {
        return tipo;
    }
    
    public int getEnergia() {
        return energia;
    }
    
    public void alterarEnergia(int delta) {
        this.energia += delta;
    }
    
    public int getPosicao() {
        return posicao;
    }
    
    public void setPosicao(int novaPosicao) {
        this.posicao = novaPosicao;
    }
    
    public boolean estaVivo() {
        return energia > 0;
    }
}
