package modelo;

import enums.TipoCarta;
import enums.TipoCasa;
import java.util.Optional;
import java.util.Scanner;

public class Casa {
    private final TipoCasa tipo;
    private final int posicao;
    private final Baralho baralho;
    private final GerenciadorQuiz gerenciadorQuiz;
    private Pergunta perguntaAtual;
    
    public Casa(TipoCasa tipo, int posicao, GerenciadorQuiz gerenciadorQuiz) {
        this.tipo = tipo;
        this.posicao = posicao;
        this.baralho = tipo.temCarta() ? new Baralho(tipo.name()) : null;
        this.gerenciadorQuiz = gerenciadorQuiz;
        this.perguntaAtual = tipo == TipoCasa.QUIZ ? gerenciadorQuiz.sortearPergunta() : null;
    }
    
    public void aplicarEfeito(Jogador jogador, Scanner scanner) {
        // Aplica o efeito base da casa
        jogador.alterarEnergia(tipo.getModificadorEnergia());
        
        switch (tipo) {
            case ALIMENTO:
            case AMEACA:
            case EVENTO:
                if (tipo.temCarta() && baralho != null) {
                    Optional<Carta> carta = baralho.comprar();
                    if (carta.isPresent()) {
                        util.ConsoleUtil.pausar(1000);
                        String mensagem = switch (tipo) {
                            case ALIMENTO -> "\nProcurando alimento...";
                            case AMEACA -> "\nHmm... tem algo estranho...";
                            case EVENTO -> "\nAlgo está acontecendo...";
                            default -> "\nVocê pescou uma carta...";
                        };
                        util.ConsoleUtil.imprimirDevagar(mensagem, 100);
                        util.ConsoleUtil.pausar(500);
                        util.ConsoleUtil.imprimirDevagar("\n" + carta.get().toString());
                        util.ConsoleUtil.pausar(1000);
                        carta.get().aplicarEfeito(jogador);
                    }
                }
                break;
                
            case DICA:
                if (jogador.getDicaAtual() == null && perguntaAtual != null) {
                    util.ConsoleUtil.pausar(500);
                    perguntaAtual.mostrarDica();
                    jogador.setDicaAtual(perguntaAtual.getDica());
                } else {
                    util.ConsoleUtil.imprimirDevagar("\nVocê já possui uma dica!");
                }
                break;
                
            case QUIZ:
                if (perguntaAtual != null) {
                    util.ConsoleUtil.pausar(1000);
                    perguntaAtual.exibirPergunta();
                    
                    if (jogador.getDicaAtual() != null) {
                        util.ConsoleUtil.imprimirDevagar("\nVocê tem uma dica disponível: " + jogador.getDicaAtual());
                        jogador.limparDica();
                    }
                    
                    util.ConsoleUtil.imprimirDevagar("\nEscolha sua resposta (1-4): ");
                    int resposta = scanner.nextInt();
                    scanner.nextLine(); // Consome o \n
                    
                    gerenciadorQuiz.processarResposta(perguntaAtual, resposta, jogador);
                    perguntaAtual = gerenciadorQuiz.sortearPergunta(); // Nova pergunta para próxima vez
                }
                break;
                
            default:
                break;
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
