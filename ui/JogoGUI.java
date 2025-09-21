package ui;

import modelo.*;
import enums.Mamifero;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class JogoGUI extends JFrame {
    private Jogo jogo;
    private List<Jogador> jogadores;
    private Tabuleiro tabuleiro;
    private Dado dado;
    private int jogadorAtual;
    private boolean jogoTerminou;
    
    // Componentes da interface
    private JPanel painelPrincipal;
    private JPanel painelTabuleiro;
    private JPanel painelInfo;
    private JPanel painelControles;
    private JLabel labelJogadorAtual;
    private JLabel labelEnergia;
    private JLabel labelConhecimento;
    private JLabel labelPosicao;
    private JButton botaoRolarDado;
    private JLabel labelResultadoDado;
    private JTextArea areaLog;
    private JScrollPane scrollLog;
    
    // Cores do tema
    private static final Color COR_OCEANO = new Color(0, 119, 190);
    private static final Color COR_OCEANO_CLARO = new Color(173, 216, 230);
    private static final Color COR_AREIA = new Color(238, 203, 173);
    private static final Color COR_CORAL = new Color(255, 127, 80);
    private static final Color COR_ALGA = new Color(46, 125, 50);
    
    public JogoGUI() {
        this.jogadores = new ArrayList<>();
        this.tabuleiro = new Tabuleiro();
        this.dado = new Dado();
        this.jogadorAtual = 0;
        this.jogoTerminou = false;
        
        configurarJanela();
        inicializarComponentes();
        configurarLayout();
        configurarEventos();
        
        // Inicia com a tela de configuração
        mostrarTelaConfiguracaoJogadores();
    }
    
    private void configurarJanela() {
        setTitle("🌊 Jogo Vida Marinha - JVMM");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Icone da janela (opcional)
        try {
            // setIconImage(new ImageIcon("resources/icon.png").getImage());
        } catch (Exception e) {
            // Ignora se nao encontrar o icone
        }
    }
    
    private void inicializarComponentes() {
        painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(COR_OCEANO_CLARO);
        
        // Painel do tabuleiro
        painelTabuleiro = new JPanel();
        painelTabuleiro.setBackground(COR_OCEANO);
        painelTabuleiro.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.WHITE, 2),
            "Tabuleiro do Oceano",
            0, 0, new Font("Arial", Font.BOLD, 16), Color.WHITE
        ));
        
        // Painel de informações do jogador
        painelInfo = new JPanel(new GridLayout(4, 1, 5, 5));
        painelInfo.setBackground(COR_AREIA);
        painelInfo.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(COR_OCEANO, 2),
            "Informações do Jogador",
            0, 0, new Font("Arial", Font.BOLD, 14), COR_OCEANO
        ));
        
        labelJogadorAtual = new JLabel("Jogador: -");
        labelEnergia = new JLabel("Energia: -");
        labelConhecimento = new JLabel("Conhecimento: -");
        labelPosicao = new JLabel("Posição: -");
        
        Font fonteInfo = new Font("Arial", Font.PLAIN, 14);
        labelJogadorAtual.setFont(fonteInfo);
        labelEnergia.setFont(fonteInfo);
        labelConhecimento.setFont(fonteInfo);
        labelPosicao.setFont(fonteInfo);
        
        painelInfo.add(labelJogadorAtual);
        painelInfo.add(labelEnergia);
        painelInfo.add(labelConhecimento);
        painelInfo.add(labelPosicao);
        
        // Painel de controles
        painelControles = new JPanel(new FlowLayout());
        painelControles.setBackground(COR_CORAL);
        
        botaoRolarDado = new JButton("🎲 Rolar Dado");
        botaoRolarDado.setFont(new Font("Arial", Font.BOLD, 16));
        botaoRolarDado.setBackground(Color.WHITE);
        botaoRolarDado.setForeground(COR_OCEANO);
        botaoRolarDado.setPreferredSize(new Dimension(150, 40));
        
        labelResultadoDado = new JLabel("Resultado: -");
        labelResultadoDado.setFont(new Font("Arial", Font.BOLD, 16));
        labelResultadoDado.setForeground(Color.WHITE);
        
        painelControles.add(botaoRolarDado);
        painelControles.add(Box.createHorizontalStrut(20));
        painelControles.add(labelResultadoDado);
        
        // Area de log
        areaLog = new JTextArea(8, 30);
        areaLog.setEditable(false);
        areaLog.setBackground(new Color(248, 248, 248));
        areaLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        scrollLog = new JScrollPane(areaLog);
        scrollLog.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(COR_OCEANO, 1),
            "Log do Jogo",
            0, 0, new Font("Arial", Font.BOLD, 12), COR_OCEANO
        ));
    }
    
    private void configurarLayout() {
        // Layout principal
        painelPrincipal.add(painelTabuleiro, BorderLayout.CENTER);
        
        // Painel lateral direito
        JPanel painelLateral = new JPanel(new BorderLayout());
        painelLateral.add(painelInfo, BorderLayout.NORTH);
        painelLateral.add(scrollLog, BorderLayout.CENTER);
        painelLateral.setPreferredSize(new Dimension(300, 0));
        
        painelPrincipal.add(painelLateral, BorderLayout.EAST);
        painelPrincipal.add(painelControles, BorderLayout.SOUTH);
        
        add(painelPrincipal);
        
        // Inicializa o tabuleiro visual
        criarTabuleiroVisual();
    }
    
    private void criarTabuleiroVisual() {
        painelTabuleiro.setLayout(new GridLayout(6, 4, 5, 5));
        painelTabuleiro.removeAll();
        
        for (int i = 0; i < 24; i++) {
            Casa casa = tabuleiro.getCasa(i);
            JPanel painelCasa = new JPanel(new BorderLayout());
            painelCasa.setPreferredSize(new Dimension(80, 80));
            painelCasa.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            
            // Cor baseada no tipo da casa
            Color corCasa;
            String emoji;
            switch (casa.getTipo()) {
                case ALIMENTO:
                    corCasa = COR_ALGA;
                    emoji = "🐟";
                    break;
                case AMEACA:
                    corCasa = Color.RED;
                    emoji = "🦈";
                    break;
                case EVENTO:
                    corCasa = new Color(255, 193, 7);
                    emoji = "⚡";
                    break;
                case DICA:
                    corCasa = new Color(156, 39, 176);
                    emoji = "💡";
                    break;
                case QUIZ:
                    corCasa = COR_CORAL;
                    emoji = "❓";
                    break;
                default:
                    corCasa = Color.GRAY;
                    emoji = "?";
            }
            
            painelCasa.setBackground(corCasa);
            
            JLabel labelCasa = new JLabel("<html><center>" + emoji + "<br>" + i + "</center></html>");
            labelCasa.setHorizontalAlignment(SwingConstants.CENTER);
            labelCasa.setForeground(Color.WHITE);
            labelCasa.setFont(new Font("Arial", Font.BOLD, 12));
            
            painelCasa.add(labelCasa, BorderLayout.CENTER);
            painelTabuleiro.add(painelCasa);
        }
        
        painelTabuleiro.revalidate();
        painelTabuleiro.repaint();
    }
    
    private void configurarEventos() {
        botaoRolarDado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                executarTurno();
            }
        });
    }
    
    private void mostrarTelaConfiguracaoJogadores() {
        JDialog dialogoConfig = new JDialog(this, "Configuração do Jogo", true);
        dialogoConfig.setSize(400, 300);
        dialogoConfig.setLocationRelativeTo(this);
        
        JPanel painelConfig = new JPanel(new BorderLayout());
        painelConfig.setBackground(COR_OCEANO_CLARO);
        
        JLabel titulo = new JLabel("🌊 Configurar Jogadores", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(COR_OCEANO);
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        JPanel painelJogadores = new JPanel(new GridLayout(4, 2, 10, 10));
        painelJogadores.setBackground(COR_OCEANO_CLARO);
        painelJogadores.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField[] camposNome = new JTextField[4];
        JComboBox<Mamifero>[] combosMamifero = new JComboBox[4];
        
        for (int i = 0; i < 4; i++) {
            painelJogadores.add(new JLabel("Jogador " + (i + 1) + ":"));
            
            JPanel painelJogador = new JPanel(new GridLayout(2, 1, 5, 5));
            painelJogador.setBackground(COR_OCEANO_CLARO);
            
            camposNome[i] = new JTextField();
            combosMamifero[i] = new JComboBox<>(Mamifero.values());
            
            painelJogador.add(camposNome[i]);
            painelJogador.add(combosMamifero[i]);
            
            painelJogadores.add(painelJogador);
        }
        
        JButton botaoIniciar = new JButton("🚀 Iniciar Jogo");
        botaoIniciar.setFont(new Font("Arial", Font.BOLD, 16));
        botaoIniciar.setBackground(COR_CORAL);
        botaoIniciar.setForeground(Color.WHITE);
        
        botaoIniciar.addActionListener(e -> {
            jogadores.clear();
            for (int i = 0; i < 4; i++) {
                String nome = camposNome[i].getText().trim();
                if (!nome.isEmpty()) {
                    jogadores.add(new Jogador(nome, (Mamifero) combosMamifero[i].getSelectedItem()));
                }
            }
            
            if (jogadores.size() < 2) {
                JOptionPane.showMessageDialog(dialogoConfig, 
                    "É necessário pelo menos 2 jogadores!", 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            dialogoConfig.dispose();
            iniciarJogo();
        });
        
        painelConfig.add(titulo, BorderLayout.NORTH);
        painelConfig.add(painelJogadores, BorderLayout.CENTER);
        painelConfig.add(botaoIniciar, BorderLayout.SOUTH);
        
        dialogoConfig.add(painelConfig);
        dialogoConfig.setVisible(true);
    }
    
    private void iniciarJogo() {
        atualizarInterface();
        adicionarLog("🌊 Jogo iniciado com " + jogadores.size() + " jogadores!");
        adicionarLog("Turno do jogador: " + jogadores.get(jogadorAtual).getNome());
    }
    
    private void executarTurno() {
        if (jogoTerminou) return;
        
        Jogador jogador = jogadores.get(jogadorAtual);
        
        if (!jogador.estaVivo()) {
            proximoJogador();
            return;
        }
        
        // Rola o dado
        int valorDado = dado.rolar();
        labelResultadoDado.setText("Resultado: " + valorDado);
        
        // Move o jogador
        int novaPosicao = jogador.getPosicao() + valorDado;
        jogador.setPosicao(novaPosicao);
        
        adicionarLog(jogador.getNome() + " rolou " + valorDado + " e foi para a posição " + (novaPosicao % 24));
        
        // Aplica efeito da casa
        Casa casaAtual = tabuleiro.getCasa(novaPosicao);
        adicionarLog("Caiu em uma casa de " + casaAtual.getTipo());
        
        // Simula o efeito da casa (versão simplificada)
        aplicarEfeitoCasa(casaAtual, jogador);
        
        atualizarInterface();
        atualizarTabuleiroVisual();
        
        // Verifica fim de jogo
        if (contarJogadoresVivos() <= 1) {
            jogoTerminou = true;
            anunciarVencedor();
        } else {
            proximoJogador();
        }
    }
    
    private void aplicarEfeitoCasa(Casa casa, Jogador jogador) {
        switch (casa.getTipo()) {
            case ALIMENTO:
                jogador.alterarEnergia(2);
                adicionarLog("+" + jogador.getNome() + " ganhou 2 de energia! 🐟");
                break;
            case AMEACA:
                jogador.alterarEnergia(-2);
                adicionarLog("-" + jogador.getNome() + " perdeu 2 de energia! 🦈");
                break;
            case EVENTO:
                // Evento aleatório simples
                int efeito = (int)(Math.random() * 3) - 1; // -1, 0, ou 1
                jogador.alterarEnergia(efeito);
                if (efeito > 0) {
                    adicionarLog("+" + jogador.getNome() + " teve sorte! +" + efeito + " energia ⚡");
                } else if (efeito < 0) {
                    adicionarLog("-" + jogador.getNome() + " teve azar! " + efeito + " energia ⚡");
                } else {
                    adicionarLog("=" + jogador.getNome() + " - evento neutro ⚡");
                }
                break;
            case DICA:
                adicionarLog("💡 " + jogador.getNome() + " recebeu uma dica!");
                break;
            case QUIZ:
                jogador.aumentarConhecimento(1);
                adicionarLog("🧠 " + jogador.getNome() + " ganhou 1 de conhecimento!");
                break;
        }
        
        if (!jogador.estaVivo()) {
            adicionarLog("☠️ " + jogador.getNome() + " foi eliminado!");
        }
    }
    
    private void atualizarInterface() {
        if (jogadores.isEmpty()) return;
        
        Jogador jogador = jogadores.get(jogadorAtual);
        labelJogadorAtual.setText("Jogador: " + jogador.getNome() + " (" + jogador.getTipo() + ")");
        labelEnergia.setText("Energia: " + jogador.getEnergia());
        labelConhecimento.setText("Conhecimento: " + jogador.getConhecimento());
        labelPosicao.setText("Posição: " + (jogador.getPosicao() % 24));
        
        // Desabilita botão se jogador morreu
        botaoRolarDado.setEnabled(jogador.estaVivo() && !jogoTerminou);
    }
    
    private void atualizarTabuleiroVisual() {
        // Remove todos os marcadores de jogador
        for (Component comp : painelTabuleiro.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel painelCasa = (JPanel) comp;
                // Remove componentes de jogador se existirem
                if (painelCasa.getComponentCount() > 1) {
                    painelCasa.remove(painelCasa.getComponentCount() - 1);
                }
            }
        }
        
        // Adiciona marcadores dos jogadores vivos
        for (int i = 0; i < jogadores.size(); i++) {
            Jogador jogador = jogadores.get(i);
            if (jogador.estaVivo()) {
                int posicao = jogador.getPosicao() % 24;
                JPanel painelCasa = (JPanel) painelTabuleiro.getComponent(posicao);
                
                JLabel marcadorJogador = new JLabel("👤");
                marcadorJogador.setForeground(i == jogadorAtual ? Color.YELLOW : Color.WHITE);
                marcadorJogador.setFont(new Font("Arial", Font.BOLD, 16));
                
                painelCasa.add(marcadorJogador, BorderLayout.SOUTH);
            }
        }
        
        painelTabuleiro.revalidate();
        painelTabuleiro.repaint();
    }
    
    private void proximoJogador() {
        do {
            jogadorAtual = (jogadorAtual + 1) % jogadores.size();
        } while (!jogadores.get(jogadorAtual).estaVivo() && contarJogadoresVivos() > 0);
        
        if (contarJogadoresVivos() > 0) {
            adicionarLog("Turno do jogador: " + jogadores.get(jogadorAtual).getNome());
            atualizarInterface();
        }
    }
    
    private int contarJogadoresVivos() {
        return (int) jogadores.stream().filter(Jogador::estaVivo).count();
    }
    
    private void anunciarVencedor() {
        Jogador vencedor = jogadores.stream()
            .filter(Jogador::estaVivo)
            .findFirst()
            .orElse(null);
        
        String mensagem;
        if (vencedor != null) {
            mensagem = "🏆 VENCEDOR: " + vencedor.getNome() +
                      "\nMamífero: " + vencedor.getTipo() +
                      "\nEnergia: " + vencedor.getEnergia() +
                      "\nConhecimento: " + vencedor.getConhecimento() +
                      "\nPontuação Total: " + vencedor.getPontuacaoTotal();
        } else {
            mensagem = "💀 EMPATE - Todos os jogadores foram eliminados!";
        }
        
        adicionarLog("=== FIM DE JOGO ===");
        adicionarLog(mensagem);
        
        JOptionPane.showMessageDialog(this, mensagem, "Fim de Jogo", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void adicionarLog(String mensagem) {
        areaLog.append(mensagem + "\n");
        areaLog.setCaretPosition(areaLog.getDocument().getLength());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new JogoGUI().setVisible(true);
        });
    }
}
