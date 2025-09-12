package modelo;

import enums.TipoCarta;

public class Carta {
    private final TipoCarta tipo;
    private final String titulo;
    private final String descricao;
    
    public Carta(TipoCarta tipo, String titulo, String descricao) {
        this.tipo = tipo;
        this.titulo = titulo;
        this.descricao = descricao;
    }
    
    public void aplicarEfeito(Jogador jogador) {
        jogador.alterarEnergia(tipo.getModificadorEnergia());
    }
    
    public TipoCarta getTipo() {
        return tipo;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    @Override
    public String toString() {
        return String.format("=== %s ===\n%s", titulo, descricao);
    }
}
