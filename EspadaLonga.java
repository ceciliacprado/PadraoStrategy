import java.util.Random;

public class EspadaLonga implements Arma {
    private Random random = new Random();

    public String getNome() { return "Espada Longa"; }
    public int getDanoBase() { return 15; }
    public int getCustoMana() { return 0; }
    public boolean podeUsar(Personagem personagem) { return personagem.getForca() >= 10; }

    public void aplicarEfeitoEspecial(Personagem alvo) {
        if (random.nextInt(100) < 30) { // 30% chance
            alvo.adicionarStatus(new StatusEfeito("Sangramento", 5, 3));
            System.out.println(alvo.getNome() + " sofreu Sangramento!");
        }
    }
}
