public class StatusEfeito {
    private String nome;
    private int danoPorTurno;
    private int duracao;

    public StatusEfeito(String nome, int danoPorTurno, int duracao) {
        this.nome = nome;
        this.danoPorTurno = danoPorTurno;
        this.duracao = duracao;
    }

    public String getNome() {
        return nome;
    }

    public int getDanoPorTurno() {
        return danoPorTurno;
    }

    public int getDuracao() {
        return duracao;
    }

    public void reduzirDuracao() {
        duracao--;
    }
}
