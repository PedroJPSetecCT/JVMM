package modelo;

import enums.TipoCasa;
import java.util.ArrayList;
import java.util.List;

public class Tabuleiro {
    private final List<Casa> casas;
    private static final int NUMERO_CASAS = 24;
    
    public Tabuleiro() {
        casas = new ArrayList<Casa>(NUMERO_CASAS);
        inicializarCasas();
    }
    
    private void inicializarCasas() {
        for (int i = 0; i < NUMERO_CASAS; i++) {
            // Alterna entre ALIMENTO e AMEACA
            TipoCasa tipo = (i % 2 == 0) ? TipoCasa.ALIMENTO : TipoCasa.AMEACA;
            casas.add(new Casa(tipo, i));
        }
    }
    
    public Casa getCasa(int posicao) {
        // Garante que a posição sempre esteja dentro dos limites do tabuleiro
        return casas.get(Math.floorMod(posicao, NUMERO_CASAS));
    }
    
    public int getNumCasas() {
        return NUMERO_CASAS;
    }
}
