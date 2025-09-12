package modelo;

import enums.TipoCarta;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Baralho {
    private final List<Carta> cartas;
    private final String nome;
    
    public Baralho(String nome) {
        this.nome = nome;
        this.cartas = new ArrayList<>();
        inicializarCartas();
    }
    
    private void inicializarCartas() {
        // Cartas de Alimento
        adicionarCarta(TipoCarta.ALIMENTO, "Cardume de Peixes", "Um abundante cardume cruza seu caminho!");
        adicionarCarta(TipoCarta.ALIMENTO, "Banco de Plâncton", "Uma rica fonte de alimento marinho!");
        adicionarCarta(TipoCarta.ALIMENTO, "Lula Gigante", "Uma refeição substancial aparece!");
        
        // Cartas de Ameaça
        adicionarCarta(TipoCarta.AMEACA, "Rede de Pesca", "Cuidado com as redes dos pescadores!");
        adicionarCarta(TipoCarta.AMEACA, "Vazamento de Óleo", "A poluição afeta sua saúde!");
        adicionarCarta(TipoCarta.AMEACA, "Predador Natural", "Um predador está à espreita!");
        
        // Eventos Bons
        adicionarCarta(TipoCarta.EVENTO_BOM, "Corrente Favorável", "A corrente marinha te ajuda a economizar energia!");
        adicionarCarta(TipoCarta.EVENTO_BOM, "Água Limpa", "Águas claras facilitam sua navegação!");
        
        // Eventos Ruins
        adicionarCarta(TipoCarta.EVENTO_RUIM, "Tempestade", "Uma tempestade dificulta sua movimentação!");
        adicionarCarta(TipoCarta.EVENTO_RUIM, "Águas Turvas", "A visibilidade está muito baixa!");
    }
    
    private void adicionarCarta(TipoCarta tipo, String titulo, String descricao) {
        cartas.add(new Carta(tipo, titulo, descricao));
    }
    
    public void embaralhar() {
        Collections.shuffle(cartas);
    }
    
    public Optional<Carta> comprar() {
        if (cartas.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(cartas.remove(0));
    }
    
    public boolean temCartas() {
        return !cartas.isEmpty();
    }
    
    public int quantidadeCartas() {
        return cartas.size();
    }
    
    public String getNome() {
        return nome;
    }
}
