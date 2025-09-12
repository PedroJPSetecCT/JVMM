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
        GerenciadorQuiz gerenciadorQuiz = new GerenciadorQuiz();
        
        for (int i = 0; i < NUMERO_CASAS; i++) {
            TipoCasa tipo;
            
            // Casas de QUIZ nos cantos (0, 6, 12, 18)
            if (i % 6 == 0) {
                tipo = TipoCasa.QUIZ;
            }
            // Casas de DICA antes dos QUIZ (5, 11, 17, 23)
            else if ((i + 1) % 6 == 0) {
                tipo = TipoCasa.DICA;
            }
            // Outras casas seguem o padrão alternado
            else {
                switch (i % 3) {
                    case 0:
                        tipo = TipoCasa.ALIMENTO;
                        break;
                    case 1:
                        tipo = TipoCasa.AMEACA;
                        break;
                    default:
                        tipo = TipoCasa.EVENTO;
                }
            }
            
            casas.add(new Casa(tipo, i, gerenciadorQuiz));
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
