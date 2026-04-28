package trabalho_pratico;

public class Main {
    public static void main(String[] args) {
        
        Usuario usuario = new Usuario("Jose", 25);
        usuario.monstrar_usuario();

        Locadora locadora = new Locadora();

        Filme f1 = new FilmeLancamento(1, "The Batman", 12.0);
        Filme f2 = new FilmeAntigo(2, "Django Livre", 8.0);

        locadora.adicionarFilme(f1);
        locadora.adicionarFilme(f2);

        System.out.println("--- FILMES DISPONÍVEIS ---");
        locadora.listarFilmes();

        System.out.println("\n--- ALUGANDO FILME ID 1 ---");
        locadora.alugarFilme(1);

        System.out.println("\n--- ESTADO ATUAL ---");
        locadora.listarFilmes();

        System.out.println("\n--- DEVOLVENDO FILME ID 1 ---");
        locadora.devolverFilme(1);

        System.out.println("\n--- APLICANDO DESCONTO NO FILME ANTIGO ---");
        if (f2 instanceof FilmeAntigo) {
            ((FilmeAntigo) f2).aplicarDesconto(10);
        }

        System.out.println("\n--- ESTADO FINAL ---");
        locadora.listarFilmes();
    }
}