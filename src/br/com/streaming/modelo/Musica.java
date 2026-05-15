package br.com.streaming.modelo;

import br.com.streaming.util.FormatadorTempo;

public class Musica extends ItemReproducao {

    private String artista;
    private int duracaoSegundos;
    private String genero;
    private int reproducoes;

    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        super(titulo);
        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    @Override
    public void reproduzir() {
        reproducoes++;
        System.out.println("🎵 Reproduzindo: " + nome + " - " + artista);
    }

    @Override
    public void pausar() {
        System.out.println("⏸ Música pausada.");
    }

    @Override
    public void parar() {
        System.out.println("⏹ Música encerrada.");
    }

    @Override
    public int getDuracaoTotal() {
        return duracaoSegundos;
    }

    public void exibirDetalhes() {
        System.out.printf("%s | %s | %s | %s%n",
                nome,
                artista,
                FormatadorTempo.formatar(duracaoSegundos),
                genero);
    }

    public String getArtista() {
        return artista;
    }

    public String getGenero() {
        return genero;
    }

    public int getReproducoes() {
        return reproducoes;
    }
}
