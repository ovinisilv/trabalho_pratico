package trabalho_pratico;

import java.util.ArrayList;



class Locadora {
    private ArrayList<Filme> lista = new ArrayList<>();

    public void adicionarFilme(Filme f) {
        lista.add(f);
    }

    public void listarFilmes() {
        for (Filme f : lista) {
            System.out.printf("ID: %d | %s | R$ %.2f | Disponível: %s%n",
                    f.getId(),
                    f.getNomeFilme(),
                    f.calcularValorAluguel(),
                    f.isDisponivel() ? "Sim" : "Não");
        }
    }

    public Filme buscarPorId(int id) {
        for (Filme f : lista) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }

    public void alugarFilme(int id) {
        Filme f = buscarPorId(id);
        if (f != null && f.isDisponivel()) {
            f.setDisponivel(false);
            System.out.println("Filme alugado com sucesso!");
        } else {
            System.out.println("Filme indisponível ou não encontrado.");
        }
    }

    public void devolverFilme(int id) {
        Filme f = buscarPorId(id);
        if (f != null && !f.isDisponivel()) {
            f.setDisponivel(true);
            System.out.println("Filme devolvido com sucesso!");
        } else {
            System.out.println("Filme não encontrado ou já disponível.");
        }
    }
}