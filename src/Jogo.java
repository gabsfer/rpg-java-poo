import java.util.Scanner;

public class Jogo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Mostrar menu de heróis disponíveis
        Heroi knight = criarKnight();
        Heroi sorcerer = criarSorcerer();
        Heroi druid = criarDruid();
        Heroi paladin = criarPaladin();

        mostrarApresentacoes(knight, sorcerer, druid, paladin);

        // 2. Usuário seleciona o herói (repete até digitar uma opção válida)
        int menuOpcaoEscolhida = sc.nextInt();
        Heroi heroiSelecionado = selecionarHeroi(menuOpcaoEscolhida, knight, sorcerer, druid, paladin);

        // 3. Mostrar o monstro
        Monstro demodras = criarCriatura();

        historia();
        demodras.mostrarApresentacao();

        // 4. Turnos de combate (loop)
        boolean jogoAcabou = false;

        do {
            // 4.1 Turno do herói
            realizarTurnoDoHeroi(sc, heroiSelecionado, demodras);

            // 4.2 Mostra as vidas antes de verificar o fim do jogo
            mostrarVida(heroiSelecionado, demodras);
            jogoAcabou = verificarFimDeJogo(demodras, heroiSelecionado);

            if (!jogoAcabou) {
                // 4.3 Turno do monstro
                realizarTurnoDemodras(demodras, heroiSelecionado);

                // 4.4 Mostra as vidas ANTES de verificar o fim do jogo
                mostrarVida(heroiSelecionado, demodras);
                jogoAcabou = verificarFimDeJogo(demodras, heroiSelecionado);
            }

        } while (!jogoAcabou);
    }

    private static Monstro criarCriatura() {
        return new Monstro(
                "Demodras", 100, 15, 5,
                2, "Cuspir magma!", 0.2
        );
    }

    private static Heroi criarPaladin() {
        return new Heroi(
                "Paladin", 85, 18, 5,
                "Arqueiro", 2, 1, "Atirador de Elite!"
        );
    }

    private static Heroi criarDruid() {
        return new Heroi(
                "Druid", 70, 15, 8,
                "Curandeiro", 2, 2, "Inverno Eterno!"
        );
    }

    private static Heroi criarSorcerer() {
        return new Heroi(
                "Sorcerer", 75, 20, 8,
                "Feiticeiro", 3, 2, "Fúria dos Céus!"
        );
    }

    private static Heroi criarKnight() {
        return new Heroi(
                "Knight", 100, 18, 10,
                "Tank", 1, 1, "Fúria!"
        );
    }

    private static boolean verificarFimDeJogo(Monstro demodras, Heroi heroi) {
        if (demodras.estaMorto()) {
            System.out.println("Você conseguiu enfrentar a Demodras e foi direto para a cidade contar seu feito!");
            return true;
        }

        if (heroi.estaMorto()) {
            System.out.println("Você morreu.");
            return true;
        }
        return false;
    }

    private static void realizarTurnoDemodras(Monstro demodras, Heroi heroiSelecionado) {
        System.out.println(" --- Turno da Demodras --- ");
        demodras.regenerarVida();
        demodras.atacar(heroiSelecionado);
    }

    private static void mostrarVida(Heroi heroiSelecionado, Monstro demodras) {
        System.out.println();
        heroiSelecionado.mostrarVida();
        demodras.mostrarVida();
        System.out.println();
    }

    private static void realizarTurnoDoHeroi(Scanner sc, Heroi heroiSelecionado, Monstro demodras) {
        System.out.println();
        System.out.println(" --- Seu turno! --- ");
        System.out.println("1 - Atacar / 2 - Usar ataque crítico / 3 - Beber poção de vida");
        int opcaoJogador = sc.nextInt();

        switch(opcaoJogador) {
            case 1:
                heroiSelecionado.atacar(demodras);
                break;
            case 2:
                heroiSelecionado.usarAtaqueCritico(demodras);
                break;
            case 3:
                heroiSelecionado.usarPocaaoVida();
                break;
        }
    }

    private static void historia() {
        System.out.println("Os estudiosos contam pelas ruas de Venore sobre um dragão que habita uma profunda caverna nas planícies de Havoc.");
        System.out.println("Para você, era apenas mais uma história que contavam e resolve ir até lá para provar que não era real.");
        System.out.println("Você sai da cidade com apenas um objetivo: Havoc.");
        System.out.println();
        System.out.println("Horas caminhando e você finalmente encontra essa tal caverna que tantos tinham medo de ir.");
        System.out.println("Ao adentrar a caverna, você percebe uma temperatura mais quente que o normal, mas continua.");
        System.out.println("Você continua descendo pela caverna até achar uma escada de pedras. Confiante, você vai até ela e desce para o próximo andar.");
        System.out.println("Nada havia acontecido até você descer essa escada...");
        System.out.println();
        System.out.println("De repente, um ambiente que estava totalmente calado, se torna seu pior pesadelo!");
        System.out.println("Têm passos pesados se aproximando e daquele silêncio surge um grito ensurdecedor.");
        System.out.println();
        System.out.println("AAAAAAAAAAAAARRGHHHHHH!!!");
        System.out.println();
        System.out.println("Demodras! Os poucos que sobreviveram, dizem ser um dragão que descansa abraçado pelo");
        System.out.println("calor do inferno. Outros dizem que não é um dragão, mas sim um demônio transformado");
        System.out.println("que se alimenta do magma que expele os vulcões e é capaz de dispará-lo a vontade.");
        System.out.println();
    }

    private static Heroi selecionarHeroi(int menuOpcaoEscolhida,
                                         Heroi knight,
                                         Heroi sorcerer,
                                         Heroi druid,
                                         Heroi paladin) {
        return switch (menuOpcaoEscolhida) {
            case 1 -> knight;
            case 2 -> sorcerer;
            case 3 -> druid;
            case 4 -> paladin;
            default -> null;
        };
    }

    private static void mostrarApresentacoes(Heroi knight, Heroi sorcerer, Heroi druid, Heroi paladin) {
        System.out.println("Heróis disponíveis:");

        System.out.print("1 - ");
        knight.mostrarApresentacao();

        System.out.print("2 - ");
        sorcerer.mostrarApresentacao();

        System.out.print("3 - ");
        druid.mostrarApresentacao();

        System.out.print("4 - ");
        paladin.mostrarApresentacao();

        System.out.println("Escolha seu herói!");
    }
}
