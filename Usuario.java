import java.util.ArrayList;

public class Usuario {
    String nome;
    ArrayList<Playlist> playlists = new ArrayList<>();

    void criarPlaylist(String nome) {
        Playlist nova = new Playlist();
        nova.nome = nome;
        this.playlists.add(nova);
    }

    Playlist getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        }
        return null;
    }

    void listarPlaylists() {
        System.out.println("\n--- Minhas Playlists ---");
        for (int i = 0; i < playlists.size(); i++) {
            System.out.println(i + ". " + playlists.get(i).nome + 
                               " (" + playlists.get(i).getQuantidadeMusicas() + " músicas)");
        }
    }
}