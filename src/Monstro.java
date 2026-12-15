public class Monstro extends Personagem {

    private int qtdRegeneracaoVida;
    private String nomeAtaqueCritico;
    private double multiplicadorDanoCritico;

    public Monstro(String nome, int vida, int ataque, int defesa, int qtdRegeneracaoVida, String nomeAtaqueCritico, double multiplicadorDanoCritico) {
        super(nome, vida, ataque, defesa);
        this.qtdRegeneracaoVida = qtdRegeneracaoVida;
        this.nomeAtaqueCritico = nomeAtaqueCritico;
        this.multiplicadorDanoCritico = multiplicadorDanoCritico;
    }

    public void regenerarVida() {
        this.vida += qtdRegeneracaoVida;
    }

    @Override
    public void atacar(Personagem alvo) {
        boolean viraAtaqueCritico = this.executarJogadaCritica();
        if (viraAtaqueCritico) {
            this.usarAtaqueCritico(alvo);
        } else {
            super.atacar(alvo);
        }
    }

    @Override
    public void mostrarApresentacao() {
            System.out.println(this.nome + " " +
                    "(Vida: " + this.vida + ", " +
                    "Ataque: " + this.ataque + ", " +
                    "Defesa: " + this.defesa + ", " +
                    "Regeneração: " + this.qtdRegeneracaoVida + ", " +
                    "Ataque Critico: " + this.nomeAtaqueCritico +")"
            );
    }

    @Override
    public void usarAtaqueCritico(Personagem alvo) {
        boolean executarJogadaCritica = this.executarJogadaCritica();

        if (executarJogadaCritica) {
            int danoCritico = this.ataque + ((int) (this.ataque * this.multiplicadorDanoCritico));
            alvo.receberDano(danoCritico);
            System.out.println(this.nome + ": Ataque crítico [" + this.nomeAtaqueCritico + "] realizado!");
        } else {
            System.out.println(this.nome + ": AAAAAAHHHH! Você não sairá daqui vivo!");
        }
    }
}
