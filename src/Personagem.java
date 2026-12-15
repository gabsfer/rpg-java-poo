public abstract class Personagem {

    protected String nome;
    protected int vida;
    protected int ataque;
    protected int defesa;

    public Personagem(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public void atacar(Personagem alvo) {
        System.out.println(this.nome + ": Ataque realizado!");
        alvo.receberDano(ataque);
    }

    public void receberDano(int dano) {
        boolean podeDefender = this.executarJogadaCritica();
        int danoReal = dano;
        if (podeDefender) {
            danoReal = Math.max(0, dano - this.defesa);
            System.out.println(this.nome + ": Defesa realizada!");
        }

        this.vida = Math.max(0, this.vida - danoReal);
    }

    public boolean estaMorto() {
        return vida <= 0;
    }

    public String getNome() {
        return this.nome;
    }

    public void mostrarVida() {
        System.out.println(this.nome + " (Vida: " + this.vida + ")");
    }

    public abstract void mostrarApresentacao();

    public abstract void usarAtaqueCritico(Personagem alvo);

    protected boolean executarJogadaCritica() {
        long umOuDois = Math.round(1 + Math.random());

        if (umOuDois == 1) {
            return false;
        }

        return true;
    }

}
