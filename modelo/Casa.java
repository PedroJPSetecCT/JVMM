package modelo;

import enums.TipoCasa;

public class Casa {
    private final TipoCasa tipo;
    private final int posicao;
    
    public Casa(TipoCasa tipo, int posicao) {
        this.tipo = tipo;
        this.posicao = posicao;
    }
    
    public void aplicarEfeito(Jogador jogador) {
        jogador.alterarEnergia(tipo.getModificadorEnergia());
    }
    
    public TipoCasa getTipo() {
        return tipo;
    }
    
    public int getPosicao() {
        return posicao;
    }
}
