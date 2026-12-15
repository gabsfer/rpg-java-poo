# RPG de combate em Java

Jogo de combate por turnos no terminal, feito para praticar **Programação Orientada a Objetos** em Java.
O jogador escolhe um herói e enfrenta **Demodras**, um dragão escondido em uma caverna nas planícies de Havoc.

## Conceitos praticados

- **Herança:** `Heroi` e `Monstro` herdam de `Personagem`
- **Classe abstrata:** `Personagem` define o contrato que as subclasses devem cumprir
- **Polimorfismo:** métodos sobrescritos com `@Override` (`atacar`, `usarAtaqueCritico`, `mostrarApresentacao`)
- **Encapsulamento:** atributos `private` e `protected`, acessados por métodos
- **Organização do fluxo do jogo:** loop `do-while` com métodos pequenos e de responsabilidade única

## Regras do jogo

- O jogo é por turnos e **sempre começa pelo herói**.
- Ao fim de cada jogada, a vida do herói e a do monstro são exibidas.
- Se a vida do herói ou do monstro zerar, o jogo termina.
- A classe `Jogo` centraliza as regras de funcionamento e de combate.

## Regras de combate

- **Ataque especial (crítico):** tem 50% de chance de ser aplicado.
- **Defesa:** ao receber dano, há 50% de chance de defender; quando defende, o dano é reduzido pelo valor da defesa.
- **Ataque normal do monstro:** tem 50% de chance de evoluir para um ataque especial.
- **Regeneração:** a cada turno, o monstro regenera parte da própria vida.
- **Poção de vida:** ao usar, o herói recupera vida e uma unidade é descontada do inventário.

> No código, o ataque especial é chamado de `ataque crítico` (`usarAtaqueCritico`).

## Personagens

### Heróis

| Herói    | Classe      | Vida | Ataque | Defesa | Críticos | Poções | Ataque especial      |
|----------|-------------|-----:|-------:|-------:|---------:|-------:|----------------------|
| Knight   | Tank        |  100 |     18 |     10 |        1 |      1 | Fúria!               |
| Sorcerer | Feiticeiro  |   75 |     20 |      8 |        3 |      2 | Fúria dos Céus!      |
| Druid    | Curandeiro  |   70 |     15 |      8 |        2 |      2 | Inverno Eterno!      |
| Paladin  | Arqueiro    |   85 |     18 |      5 |        2 |      1 | Atirador de Elite!   |

### Monstro

| Monstro  | Vida | Ataque | Defesa | Regeneração por turno | Ataque especial |
|----------|-----:|-------:|-------:|----------------------:|-----------------|
| Demodras |  100 |     15 |      5 |                     2 | Cuspir magma!   |

## Diagrama de classes

```mermaid
classDiagram
    class Personagem {
        <<abstract>>
        #String nome
        #int vida
        #int ataque
        #int defesa
        +atacar(Personagem alvo) void
        +receberDano(int dano) void
        +estaMorto() boolean
        +getNome() String
        +mostrarVida() void
        +mostrarApresentacao()* void
        +usarAtaqueCritico(Personagem alvo)* void
    }

    class Heroi {
        -String classe
        -int qtdAtaqueCritico
        -int qtdPocaoVida
        -String nomeAtaque
        +usarPocaaoVida() void
        +mostrarApresentacao() void
        +usarAtaqueCritico(Personagem alvo) void
    }

    class Monstro {
        -int qtdRegeneracaoVida
        -String nomeAtaqueCritico
        -double multiplicadorDanoCritico
        +regenerarVida() void
        +atacar(Personagem alvo) void
        +mostrarApresentacao() void
        +usarAtaqueCritico(Personagem alvo) void
    }

    Personagem <|-- Heroi
    Personagem <|-- Monstro
```

## Estrutura do projeto

```
.
├── src
│   ├── Jogo.java        # Classe principal: menu, história e loop de combate
│   ├── Personagem.java  # Classe abstrata com atributos e comportamentos comuns
│   ├── Heroi.java       # Herói: ataque crítico e poção de vida
│   └── Monstro.java     # Monstro: regeneração de vida e ataque crítico próprio
└── README.md
```

## Como executar

**Requisito:** Java 14 ou superior (o código usa `switch expression`).

### Pelo IntelliJ IDEA

1. Abra a pasta do projeto.
2. Abra `Jogo.java` e clique na seta verde ao lado do método `main`.

### Pelo terminal

```bash
cd src
javac *.java
java Jogo
```

## Exemplo de saída

```

Heróis disponíveis:
1 - Knight (Vida: 100, Ataque: 18, Defesa: 10, Ataque Critico: 1, Poção de Vida: 1)
2 - Sorcerer (Vida: 75, Ataque: 20, Defesa: 8, Ataque Critico: 3, Poção de Vida: 2)
3 - Druid (Vida: 70, Ataque: 15, Defesa: 8, Ataque Critico: 2, Poção de Vida: 2)
4 - Paladin (Vida: 85, Ataque: 18, Defesa: 5, Ataque Critico: 2, Poção de Vida: 1)
Escolha seu herói!
2

[...]

 --- Seu turno! ---
1 - Atacar / 2 - Usar ataque crítico / 3 - Beber poção de vida
1
Sorcerer: Ataque realizado!

Sorcerer (Vida: 38)
Demodras (Vida: 0)

Você conseguiu enfrentar a Demodras e foi direto para a cidade contar seu feito!
```

## Possíveis melhorias

- Validar a quantidade de poções antes de permitir o uso
- Permitir jogar novamente sem reiniciar o programa
- Criar novos monstros e níveis de dificuldade
- Adicionar testes automatizados para as regras de combate

## Autor

Feito por **Gabe**.
[LinkedIn](https://www.linkedin.com/in/gabeferreira-dev/) · [GitHub](https://github.com/gabsfer)
