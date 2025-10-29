public class ArcoElfico implements Arma {
    public String getNome() {
        return "Arco Élfico";
    }

    public int getDanoBase() {
        return 12;
    }

    public int getCustoMana() {
        return 15;
    }

    public boolean podeUsar(Personagem personagem) {
        return personagem.getDestreza() >= 8;
    }

    public void aplicarEfeitoEspecial(Personagem alvo) {
        System.out.println("Chuva de Flechas atinge todos os inimigos!");
        alvo.adicionarStatus(new StatusEfeito("DanoArea", 5, 1));
    }
}
