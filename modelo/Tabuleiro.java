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
            // Distribui os tipos de casa em um padrão regular
            TipoCasa tipo;
            switch (i % 4) {
                case 0:
                    tipo = TipoCasa.ALIMENTO;
                    break;
                case 1:
                    tipo = TipoCasa.AMEACA;
                    break;
                case 2:
                    tipo = TipoCasa.EVENTO;
                    break;
                default:
                    tipo = TipoCasa.VAZIA;
            }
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
