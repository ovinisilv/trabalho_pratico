package trabalho_pratico;

abstract class Filme {
    protected int id;
    protected String nomeFilme;
    protected double preco;
    protected boolean disponivel;

    public Filme(int id, String nome, double preco) {
        this.id = id;
        this.disponivel = true;

        if (nome != null && !nome.trim().isEmpty()) {
            this.nomeFilme = nome;
        } else {
            this.nomeFilme = "Filme indisponível";
        }

        setPreco(preco);
    }

    public int getId() { return id; }
    public String getNomeFilme() { return nomeFilme; }
    public double getPreco() { return preco; }
    public boolean isDisponivel() { return disponivel; }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            this.preco = 0.0;
        }
    }

    public abstract double calcularValorAluguel();
}

