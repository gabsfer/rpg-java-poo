public class Heroi extends Personagem {

    private String classe;
    private int qtdAtaqueCritico;
    private int qtdPocaoVida;
    private String nomeAtaque;

    public Heroi(String nome, int vida, int ataque, int defesa, String classe, int qtdAtaqueCritico, int qtdPocaoVida, String nomeAtaque) {
        super(nome, vida, ataque, defesa);
        this.classe = classe;
        this.qtdAtaqueCritico = qtdAtaqueCritico;
        this.qtdPocaoVida = qtdPocaoVida;
        this.nomeAtaque = nomeAtaque;
    }

    public void usarPocaaoVida() {
        this.vida += 50;
        this.qtdPocaoVida--;
    }

    @Override
    public void mostrarApresentacao() {
        System.out.println(this.nome + " " +
                "(Vida: " + this.vida + ", " +
                "Ataque: " + this.ataque + ", " +
                "Defesa: " + this.defesa + ", " +
                "Ataque Critico: " + this.qtdAtaqueCritico + ", " +
                "Poção de Vida: " + this.qtdPocaoVida +")"
        );
    }

    @Override
    public void usarAtaqueCritico(Personagem alvo) {
        boolean executarJogadaCritica = this.executarJogadaCritica();

        if (executarJogadaCritica && qtdAtaqueCritico > 0) {
            int danoCritico = this.ataque + ((int) (this.ataque * 0.1));
            alvo.receberDano(danoCritico);
            this.qtdAtaqueCritico--;
            System.out.println(this.nome + ": Ataque crítico [" + this.nomeAtaque + "] realizado!");
        } else {
            System.out.println(this.nome + ": Arrggh! Ataque crítico não realizado!");
        }
    }
}
