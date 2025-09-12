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
            
            System.out.println("\n=== Turno do jogador: " + jogador.getNome() + " ===");
            System.out.println("Energia atual: " + jogador.getEnergia());
            System.out.println("Posição atual: " + jogador.getPosicao());
            System.out.println("\nPressione ENTER para rolar o dado...");
            scanner.nextLine();
            
            int valorDado = dado.rolar();
            System.out.println("Valor do dado: " + valorDado);
            
            // Move o jogador
            int novaPosicao = jogador.getPosicao() + valorDado;
            jogador.setPosicao(novaPosicao);
            
            // Aplica o efeito da casa
            Casa casaAtual = tabuleiro.getCasa(novaPosicao);
            casaAtual.aplicarEfeito(jogador);
            
            System.out.println("Caiu em uma casa de " + casaAtual.getTipo());
            System.out.println("Energia após efeito: " + jogador.getEnergia());
            
            // Verifica se o jogador morreu
            if (!jogador.estaVivo()) {
                System.out.println(jogador.getNome() + " ficou sem energia e foi eliminado!");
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
            
        if (vencedor != null) {
            System.out.println("\n=== FIM DE JOGO ===");
            System.out.println("Vencedor: " + vencedor.getNome());
            System.out.println("Energia final: " + vencedor.getEnergia());
        } else {
            System.out.println("\n=== EMPATE ===");
            System.out.println("Todos os jogadores foram eliminados!");
        }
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
