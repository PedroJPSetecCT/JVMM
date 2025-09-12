package modelo;

import enums.Mamifero;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jogo {
    private final List<Jogador> jogadores;
    private final Tabuleiro tabuleiro;
    private final Dado dado;
    private int jogadorAtual;
    private boolean jogoTerminou;
    
    public Jogo() {
        this.jogadores = new ArrayList<>();
        this.tabuleiro = new Tabuleiro();
        this.dado = new Dado();
        this.jogadorAtual = 0;
        this.jogoTerminou = false;
    }
    
    public void adicionarJogador(String nome, Mamifero tipo) {
        jogadores.add(new Jogador(nome, tipo));
    }
    
    public void iniciarJogo() {
        Scanner scanner = new Scanner(System.in);
        
        while (!jogoTerminou) {
            Jogador jogador = jogadores.get(jogadorAtual);
            
            if (!jogador.estaVivo()) {
                proximoJogador();
                continue;
            }
            
            util.ConsoleUtil.limparConsole();
            util.ConsoleUtil.imprimirDevagar("\n=== Turno do jogador: " + jogador.getNome() + " ===");
            util.ConsoleUtil.imprimirDevagar("Mamífero: " + jogador.getTipo());
            util.ConsoleUtil.imprimirDevagar("Energia atual: " + jogador.getEnergia());
            util.ConsoleUtil.imprimirDevagar("Conhecimento: " + jogador.getConhecimento());
            util.ConsoleUtil.imprimirDevagar("Posição atual: " + jogador.getPosicao());
            util.ConsoleUtil.imprimirDevagar("\nPressione ENTER para rolar o dado...");
            scanner.nextLine();
            
            util.ConsoleUtil.imprimirDevagar("Rolando o dado", 200);
            for (int i = 0; i < 3; i++) {
                System.out.print(".");
                util.ConsoleUtil.pausar(500);
            }
            System.out.println();
            
            int valorDado = dado.rolar();
            util.ConsoleUtil.pausar(500);
            util.ConsoleUtil.imprimirDevagar("Valor do dado: " + valorDado);
            
            // Move o jogador
            int novaPosicao = jogador.getPosicao() + valorDado;
            jogador.setPosicao(novaPosicao);
            
            util.ConsoleUtil.pausar(1000);
            util.ConsoleUtil.imprimirDevagar("Movendo " + valorDado + " casas...", 100);
            util.ConsoleUtil.pausar(500);
            
            // Aplica o efeito da casa
            Casa casaAtual = tabuleiro.getCasa(novaPosicao);
            util.ConsoleUtil.imprimirDevagar("Caiu em uma casa de " + casaAtual.getTipo());
            util.ConsoleUtil.pausar(500);
            
            casaAtual.aplicarEfeito(jogador, scanner);
            
            util.ConsoleUtil.pausar(500);
            util.ConsoleUtil.imprimirDevagar("Energia após efeito: " + jogador.getEnergia());
            
            // Verifica se o jogador morreu
            if (!jogador.estaVivo()) {
                util.ConsoleUtil.pausar(1000);
                util.ConsoleUtil.imprimirDevagar("\n☠️  " + jogador.getNome() + " ficou sem energia e foi eliminado! ☠️", 100);
            }
            
            // Verifica se só resta um jogador vivo
            if (contarJogadoresVivos() <= 1) {
                jogoTerminou = true;
                anunciarVencedor();
            }
            
            proximoJogador();
        }
        
        scanner.close();
    }
    
    private void proximoJogador() {
        jogadorAtual = (jogadorAtual + 1) % jogadores.size();
    }
    
    private int contarJogadoresVivos() {
        return (int) jogadores.stream()
            .filter(Jogador::estaVivo)
            .count();
    }
    
    private void anunciarVencedor() {
        Jogador vencedor = jogadores.stream()
            .filter(Jogador::estaVivo)
            .findFirst()
            .orElse(null);
            
        util.ConsoleUtil.pausar(2000);
        util.ConsoleUtil.limparConsole();
            
        if (vencedor != null) {
            util.ConsoleUtil.imprimirDevagar("\n🏆 === FIM DE JOGO === 🏆", 100);
            util.ConsoleUtil.pausar(1000);
            util.ConsoleUtil.imprimirDevagar("\nVencedor: " + vencedor.getNome());
            util.ConsoleUtil.imprimirDevagar("Mamífero: " + vencedor.getTipo());
            util.ConsoleUtil.imprimirDevagar("Energia final: " + vencedor.getEnergia());
            util.ConsoleUtil.imprimirDevagar("Conhecimento: " + vencedor.getConhecimento());
            util.ConsoleUtil.imprimirDevagar("Pontuação Total: " + vencedor.getPontuacaoTotal());
        } else {
            util.ConsoleUtil.imprimirDevagar("\n💀 === EMPATE === 💀", 100);
            util.ConsoleUtil.pausar(1000);
            util.ConsoleUtil.imprimirDevagar("\nTodos os jogadores foram eliminados!", 100);
        }
        util.ConsoleUtil.pausar(2000);
    }
    
    public static void main(String[] args) {
        Jogo jogo = new Jogo();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== JOGO VIDA MARINHA ===");
        System.out.println("Quantos jogadores? (2-4)");
        int numJogadores = scanner.nextInt();
        scanner.nextLine(); // Consome o \n
        
        for (int i = 0; i < numJogadores; i++) {
            System.out.println("\nJogador " + (i + 1));
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            
            System.out.println("Escolha seu mamífero marinho:");
            for (Mamifero m : Mamifero.values()) {
                System.out.println(m.ordinal() + " - " + m.name());
            }
            int escolha = scanner.nextInt();
            scanner.nextLine(); // Consome o \n
            
            jogo.adicionarJogador(nome, Mamifero.values()[escolha]);
        }
        
        System.out.println("\nIniciando o jogo...");
        jogo.iniciarJogo();
    }
}
