package trabalho_pratico;

public class FilmeAntigo extends Filme implements Promocional{
    public FilmeAntigo(int id, String nome, double preco){
        super(id,nome,preco);
    }

    @Override
    public double calcularValorAluguel(){
        //filme antigo não possui taxa!
        return this.preco;
    }

    @Override
    public void aplicarDesconto(double porcentagem){
        this.preco -= (this.preco *(porcentagem/100));
    }
}
