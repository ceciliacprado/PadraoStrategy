public class Batalha {
    public static void iniciar(Personagem p1, Personagem p2) {
        System.out.println("Batalha entre " + p1.getNome() + " e " + p2.getNome() + " começou!");
        while (p1.estaVivo() && p2.estaVivo()) {
            p1.aplicarStatus();
            p2.aplicarStatus();

            p1.atacar(p2);
            if (!p2.estaVivo())
                break;
            p2.atacar(p1);
        }

        if (p1.estaVivo())
            System.out.println(p1.getNome() + " venceu!");
        else
            System.out.println(p2.getNome() + " venceu!");
    }
}
