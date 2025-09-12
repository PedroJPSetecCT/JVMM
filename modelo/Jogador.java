package modelo;

import enums.Mamifero;

public class Jogador {
    private String nome;
    private Mamifero tipo;
    private int energia;
    private int conhecimento;
    private int posicao;
    private String dicaAtual;
    
    public Jogador(String nome, Mamifero tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.energia = 5; // Energia inicial conforme MVP 1
        this.conhecimento = 0; // Começa sem conhecimento
        this.posicao = 0; // Começa na posição inicial do tabuleiro
        this.dicaAtual = null;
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
    
    public int getConhecimento() {
        return conhecimento;
    }
    
    public void aumentarConhecimento(int valor) {
        this.conhecimento += valor;
    }
    
    public void setDicaAtual(String dica) {
        this.dicaAtual = dica;
    }
    
    public String getDicaAtual() {
        return dicaAtual;
    }
    
    public void limparDica() {
        this.dicaAtual = null;
    }
    
    public int getPontuacaoTotal() {
        return energia + conhecimento;
    }
}
