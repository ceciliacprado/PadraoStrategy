public interface Arma {
    String getNome();
    int getDanoBase();
    int getCustoMana();
    boolean podeUsar(Personagem personagem);
    void aplicarEfeitoEspecial(Personagem alvo);
}
