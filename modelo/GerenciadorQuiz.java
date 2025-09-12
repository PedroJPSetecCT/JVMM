package modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class GerenciadorQuiz {
    private final Map<String, List<Pergunta>> perguntasPorTema;
    private final Random random;
    
    public GerenciadorQuiz() {
        this.perguntasPorTema = new HashMap<>();
        this.random = new Random();
        inicializarPerguntas();
    }
    
    private void inicializarPerguntas() {
        // Perguntas sobre Alimentação
        List<Pergunta> alimentacao = new ArrayList<>();
        alimentacao.add(new Pergunta(
            "Qual destes animais marinhos é um filtrador que se alimenta principalmente de plâncton?",
            List.of(
                "Baleia Azul",
                "Orca",
                "Foca",
                "Golfinho"
            ),
            0,
            "Este animal é o maior do mundo e usa barbatanas para filtrar alimento.",
            "Alimentação"
        ));
        
        alimentacao.add(new Pergunta(
            "Qual é a principal fonte de alimento das lontras marinhas?",
            List.of(
                "Ouriços do mar e moluscos",
                "Plâncton",
                "Pequenos peixes",
                "Algas marinhas"
            ),
            0,
            "Estes animais usam ferramentas para quebrar conchas.",
            "Alimentação"
        ));
        
        // Perguntas sobre Habitat
        List<Pergunta> habitat = new ArrayList<>();
        habitat.add(new Pergunta(
            "Em qual região os golfinhos-nariz-de-garrafa costumam viver?",
            List.of(
                "Águas costeiras tropicais e temperadas",
                "Apenas no Ártico",
                "Apenas na Antártida",
                "Apenas em rios"
            ),
            0,
            "São encontrados em quase todos os oceanos do mundo.",
            "Habitat"
        ));
        
        habitat.add(new Pergunta(
            "Onde as focas costumam descansar?",
            List.of(
                "Em praias e rochas",
                "No fundo do oceano",
                "Sempre flutuando",
                "Em cavernas submarinas"
            ),
            0,
            "Precisam de locais secos para repousar.",
            "Habitat"
        ));
        
        // Perguntas sobre Comportamento
        List<Pergunta> comportamento = new ArrayList<>();
        comportamento.add(new Pergunta(
            "Como os golfinhos se comunicam entre si?",
            List.of(
                "Através de ecolocalização e assobios",
                "Apenas por gestos",
                "Apenas por toque",
                "Não se comunicam"
            ),
            0,
            "Usam sons de alta frequência para comunicação e navegação.",
            "Comportamento"
        ));
        
        comportamento.add(new Pergunta(
            "Qual característica é comum a todos os mamíferos marinhos?",
            List.of(
                "Precisam subir à superfície para respirar",
                "Vivem apenas em água doce",
                "São todos carnívoros",
                "Não podem mergulhar fundo"
            ),
            0,
            "Mesmo vivendo na água, mantêm características básicas dos mamíferos.",
            "Comportamento"
        ));
        
        // Adiciona as perguntas ao mapa
        perguntasPorTema.put("Alimentação", alimentacao);
        perguntasPorTema.put("Habitat", habitat);
        perguntasPorTema.put("Comportamento", comportamento);
    }
    
    public Pergunta sortearPergunta() {
        // Escolhe um tema aleatório
        List<String> temas = new ArrayList<>(perguntasPorTema.keySet());
        String temaEscolhido = temas.get(random.nextInt(temas.size()));
        
        // Escolhe uma pergunta aleatória do tema
        List<Pergunta> perguntas = perguntasPorTema.get(temaEscolhido);
        return perguntas.get(random.nextInt(perguntas.size()));
    }
    
    public Pergunta sortearPerguntaPorTema(String tema) {
        List<Pergunta> perguntas = perguntasPorTema.get(tema);
        if (perguntas == null || perguntas.isEmpty()) {
            throw new IllegalArgumentException("Tema não encontrado: " + tema);
        }
        return perguntas.get(random.nextInt(perguntas.size()));
    }
    
    public boolean processarResposta(Pergunta pergunta, int resposta, Jogador jogador) {
        boolean acertou = pergunta.verificarResposta(resposta - 1); // -1 porque mostramos opções começando em 1
        
        if (acertou) {
            util.ConsoleUtil.pausar(500);
            util.ConsoleUtil.imprimirDevagar("\n✨ CORRETO! Você ganhou 2 pontos de conhecimento!");
            jogador.aumentarConhecimento(2);
        } else {
            util.ConsoleUtil.pausar(500);
            util.ConsoleUtil.imprimirDevagar("\n❌ Incorreto. Não ganhou pontos desta vez.");
        }
        
        return acertou;
    }
}
