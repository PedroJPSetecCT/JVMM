package modelo;

import java.util.List;
import java.util.ArrayList;

public class Pergunta {
    private final String texto;
    private final List<String> alternativas;
    private final int respostaCorreta;
    private final String dica;
    private final String tema;
    
    public Pergunta(String texto, List<String> alternativas, int respostaCorreta, String dica, String tema) {
        if (alternativas.size() != 4) {
            throw new IllegalArgumentException("Uma pergunta deve ter exatamente 4 alternativas");
        }
        if (respostaCorreta < 0 || respostaCorreta >= alternativas.size()) {
            throw new IllegalArgumentException("Índice da resposta correta inválido");
        }
        
        this.texto = texto;
        this.alternativas = new ArrayList<>(alternativas);
        this.respostaCorreta = respostaCorreta;
        this.dica = dica;
        this.tema = tema;
    }
    
    public String getTexto() {
        return texto;
    }
    
    public List<String> getAlternativas() {
        return new ArrayList<>(alternativas);
    }
    
    public boolean verificarResposta(int resposta) {
        return resposta == respostaCorreta;
    }
    
    public String getDica() {
        return dica;
    }
    
    public String getTema() {
        return tema;
    }
    
    public void exibirPergunta() {
        util.ConsoleUtil.imprimirDevagar("\n=== QUIZ: " + tema + " ===");
        util.ConsoleUtil.pausar(500);
        util.ConsoleUtil.imprimirDevagar("\nPergunta: " + texto);
        util.ConsoleUtil.pausar(500);
        
        for (int i = 0; i < alternativas.size(); i++) {
            util.ConsoleUtil.imprimirDevagar((i + 1) + ") " + alternativas.get(i));
        }
    }
    
    public void mostrarDica() {
        util.ConsoleUtil.imprimirDevagar("\n💡 DICA: " + dica);
    }
}
