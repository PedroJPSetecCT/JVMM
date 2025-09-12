# 🌊 Jogo Vida Marinha (JVMM)

## Sobre o projeto

**JVMM** é um jogo de tabuleiro educativo sobre mamíferos marinhos e sobrevivência no oceano.  
Os jogadores competem para acumular **energia** e **conhecimento** respondendo quizzes sobre diferentes regiões do mar.  
O objetivo é simular a cadeia alimentar e os desafios enfrentados pelos animais marinhos de forma divertida e interativa.

---

## 🎯 Objetivo do Jogo

- Sobreviver acumulando energia.
- Responder quizzes para ganhar conhecimento.
- Vencer quem tiver a maior soma de **Energia + Conhecimento** ou ser o último jogador vivo (modo competitivo).

---

## 🧩 Componentes do Jogo

- **Tabuleiro**: 24 casas, alternando entre alimento, ameaça, evento e dicas.
- **Cartas**: Alimento, Ameaças, Eventos e Dicas de Quiz.
- **Jogadores**: Cada um escolhe um mamífero marinho (baleia, golfinho, lontra, outros).
- **Dados**: 1d6 para determinar movimentação.

---

## ⚙️ Mecânicas Básicas

1. O jogador rola o dado e avança no tabuleiro.
2. Efeitos da casa são aplicados:
   - **Alimento** → ganha energia.
   - **Ameaça** → perde energia.
   - **Evento** → efeito especial.
   - **Dica** → recebe pista sobre quiz.
3. Quando cai em uma casa de **quiz**, o jogador responde perguntas para ganhar conhecimento.
4. O jogo continua em turnos até que alguém vença ou o grupo alcance os objetivos no modo cooperativo.

---

## 💻 Tecnologias

- Java 17+
- JavaFX para interface gráfica (em desenvolvimento)
- Git & GitHub para controle de versão

---

## 🚀 Como rodar

1. Clone o repositório:

```bash
git clone https://github.com/vickyAqui/JVMM.git
cd JVMM
```

2. Abra o projeto na sua IDE preferida (IntelliJ, Eclipse, VS Code).
3. Compile e rode a classe principal `modelo.Jogo`.
4. Siga as instruções no console para jogar a versão MVP inicial.

---

## 🗂 Estrutura do Projeto

```
JVMM/
│
├─ modelo/   → classes do jogo e lógica principal
├─ ui/       → interface gráfica (JavaFX)
├─ enums/    → enums do jogo (TipoCasa, Mamifero)
├─ .gitignore
└─ README.md
```

---

## 📌 Próximos Passos

- Implementar cartas e baralhos completos.
- Sistema de quizzes com perguntas por área do tabuleiro.
- Interface gráfica completa com HUD e pop-ups.
- Modo cooperativo e competitivo com pontuação final.

---

## 💡 Observações

- Este projeto está em fase **MVP 1**, com movimento básico e energia.
- Futuras versões incluirão UI completa e quizzes interativos.
