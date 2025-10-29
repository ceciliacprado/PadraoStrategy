public class CajadoArcano implements Arma {
    public String getNome() {
        return "Cajado Arcano";
    }

    public int getDanoBase() {
        return 8;
    }

    public int getCustoMana() {
        return 25;
    }

    public boolean podeUsar(Personagem personagem) {
        return personagem.getInteligencia() >= 12;
    }

    public void aplicarEfeitoEspecial(Personagem alvo) {
        alvo.adicionarStatus(new StatusEfeito("Queimadura", 10, 2));
        System.out.println(alvo.getNome() + " sofreu Queimadura!");
    }
}
