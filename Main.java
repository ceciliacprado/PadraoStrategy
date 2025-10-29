public class Main {
    public static void main(String[] args) {
        Guerreiro g = new Guerreiro("Conan");
        Arqueiro a = new Arqueiro("Legolas");
        Mago m = new Mago("Gandalf");

        Arma espada = new EspadaLonga();
        Arma arco = new ArcoElfico();
        Arma cajado = new CajadoArcano();

        g.equiparArma(espada);
        a.equiparArma(arco);
        m.equiparArma(cajado);

        Batalha.iniciar(g, a); // batalha entre guerreiro e arqueiro
    }
}
