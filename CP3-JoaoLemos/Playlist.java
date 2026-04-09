import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    // Construtor
    public Playlist(String nome) {
        setNome(nome);
        this.musicas = new ArrayList<>();
    }

    // GETTER
    public String getNome() { return nome; }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    // SETTER
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome da playlist inválido");
        this.nome = nome.trim();
    }

    // MÉTODOS
    public void adicionarMusica(Musica musica) {
        if (musica == null)
            throw new IllegalArgumentException("Música não pode ser null");
        musicas.add(musica);
    }

    public void removerMusica(int index) {
        if (index < 0 || index >= musicas.size())
            throw new IllegalArgumentException("Índice inválido");
        musicas.remove(index);
    }

    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Playlist vazia.");
            return;
        }

        for (int i = 0; i < musicas.size(); i++) {
            System.out.print(i + ". ");
            musicas.get(i).exibir();
        }
    }

    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.getDuracaoSegundos();
        }
        return total;
    }
}