package br.com.streaming.modelo;

import java.util.ArrayList;
import java.util.List;

public class Playlist extends ItemReproducao {

    private List<Musica> musicas;

    public Playlist(String nome) {
        super(nome);
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public void removerMusica(Musica musica) {
        musicas.remove(musica);
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    @Override
    public void reproduzir() {
        System.out.println("▶ Reproduzindo playlist: " + nome);

        for (Musica musica : musicas) {
            musica.reproduzir();
        }
    }

    @Override
    public void pausar() {
        System.out.println("⏸ Playlist pausada.");
    }

    @Override
    public void parar() {
        System.out.println("⏹ Playlist encerrada.");
    }

    @Override
    public int getDuracaoTotal() {
        int total = 0;

        for (Musica musica : musicas) {
            total += musica.getDuracaoTotal();
        }

        return total;
    }

    public void exibirPlaylist() {
        System.out.println("\n--- Playlist: " + nome + " ---");

        for (Musica musica : musicas) {
            musica.exibirDetalhes();
        }
    }
}
