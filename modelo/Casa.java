package modelo;

import enums.TipoCarta;
import enums.TipoCasa;
import java.util.Optional;

public class Casa {
    private final TipoCasa tipo;
    private final int posicao;
    private final Baralho baralho;
    
    public Casa(TipoCasa tipo, int posicao) {
        this.tipo = tipo;
        this.posicao = posicao;
        this.baralho = tipo.temCarta() ? new Baralho(tipo.name()) : null;
    }
    
    public void aplicarEfeito(Jogador jogador) {
        // Aplica o efeito base da casa
        jogador.alterarEnergia(tipo.getModificadorEnergia());
        
        // Se a casa tem cartas, compra e aplica o efeito da carta
        if (tipo.temCarta() && baralho != null) {
            Optional<Carta> carta = baralho.comprar();
            if (carta.isPresent()) {
                util.ConsoleUtil.pausar(1000); // Pausa dramática
                util.ConsoleUtil.imprimirDevagar("\nVocê pescou uma carta...", 100);
                util.ConsoleUtil.pausar(500);
                util.ConsoleUtil.imprimirDevagar("\n" + carta.get().toString());
                util.ConsoleUtil.pausar(1000);
                carta.get().aplicarEfeito(jogador);
            }
        }
    }
    
    public TipoCasa getTipo() {
        return tipo;
    }
    
    public int getPosicao() {
        return posicao;
    }
    
    public boolean temCartasDisponiveis() {
        return baralho != null && baralho.temCartas();
    }
}
