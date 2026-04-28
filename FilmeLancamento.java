package trabalho_pratico;

public class FilmeLancamento extends Filme {

    public FilmeLancamento(int id, String nome, double preco) {
        super(id, nome, preco);
    }

    @Override
    public double calcularValorAluguel() {
        // Se o método na classe mãe se chamar "calcularValorAluguel",
        // aqui tem que ser exatamente igual para o @Override funcionar.
        return this.preco + 5.0;
    }

    public void mostrarAviso() {
        System.out.println("ATENÇÃO!: Esse filme é um lançamento e deve ser devolvido o quanto antes.");
    }
}