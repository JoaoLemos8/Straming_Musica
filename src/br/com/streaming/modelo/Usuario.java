package br.com.streaming.modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Usuario {

    protected String nome;
    protected String email;
    protected List<Playlist> playlists;
    protected List<Musica> historico;

    protected Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.playlists = new ArrayList<>();
        this.historico = new ArrayList<>();
    }

    public void ouvirMusica(Musica musica) {
        musica.reproduzir();
        historico.add(musica);
    }

    public void criarPlaylist(String nome) {
        playlists.add(new Playlist(nome));
    }

    public void adicionarPlaylist(Playlist playlist) {
        playlists.add(playlist);
    }

    public void exibirHistorico() {
        System.out.println("\n--- Histórico ---");

        for (Musica musica : historico) {
            System.out.println(musica.getNome());
        }
    }

    public void exibirPlaylists() {
        System.out.println("\n--- Playlists de " + nome + " ---");

        for (Playlist playlist : playlists) {
            System.out.println("- " + playlist.getNome());
        }
    }

    public String getNome() {
        return nome;
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }
}
