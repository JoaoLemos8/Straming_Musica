import java.util.ArrayList;

public class Usuario {
    private String nome;
    private ArrayList<Playlist> playlists;

    // Construtor padrão
    public Usuario() {
        this.playlists = new ArrayList<>();
    }

    // Construtor parametrizado
    public Usuario(String nome) {
        this();
        setNome(nome);
    }

    // GETTERS
    public String getNome() { return nome; }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    // SETTER
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome inválido");
        this.nome = nome.trim();
    }

    // MÉTODOS
    public void criarPlaylist(String nome) {
        playlists.add(new Playlist(nome));
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("Nenhuma playlist criada.");
            return;
        }

        for (int i = 0; i < playlists.size(); i++) {
            System.out.println(i + ". " + playlists.get(i).getNome());
        }
    }

    public Playlist getPlaylist(int index) {
        if (index < 0 || index >= playlists.size())
            return null;
        return playlists.get(index);
    }
}