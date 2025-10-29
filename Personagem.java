import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int mana;
    protected int forca;
    protected int destreza;
    protected int inteligencia;
    protected Arma arma;
    protected List<StatusEfeito> status = new ArrayList<>();
    protected Random random = new Random();

    public Personagem(String nome, int vida, int mana, int forca, int destreza, int inteligencia) {
        this.nome = nome;
        this.vida = vida;
        this.mana = mana;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getMana() {
        return mana;
    }

    public int getForca() {
        return forca;
    }

    public int getDestreza() {
        return destreza;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void equiparArma(Arma arma) {
        if (arma.podeUsar(this)) {
            this.arma = arma;
            System.out.println(nome + " equipou " + arma.getNome());
        } else {
            System.out.println(nome + " não pode usar " + arma.getNome());
        }
    }

    public void atacar(Personagem alvo) {
        if (arma == null) {
            System.out.println(nome + " não tem arma equipada!");
            return;
        }

        if (mana < arma.getCustoMana()) {
            System.out.println(nome + " não tem mana suficiente para usar " + arma.getNome());
            return;
        }

        mana -= arma.getCustoMana();
        int dano = arma.getDanoBase() + random.nextInt(6); // critico simples
        alvo.receberDano(dano);
        System.out.println(nome + " atacou " + alvo.getNome() + " causando " + dano + " de dano com " + arma.getNome());

        arma.aplicarEfeitoEspecial(alvo);
    }

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0)
            vida = 0;
    }

    public void adicionarStatus(StatusEfeito efeito) {
        status.add(efeito);
    }

    public void aplicarStatus() {
        List<StatusEfeito> removidos = new ArrayList<>();
        for (StatusEfeito se : status) {
            vida -= se.getDanoPorTurno();
            se.reduzirDuracao();
            if (se.getDuracao() <= 0)
                removidos.add(se);
        }
        status.removeAll(removidos);
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}
