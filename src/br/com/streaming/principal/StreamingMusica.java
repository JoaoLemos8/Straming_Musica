package br.com.streaming.principal;

import br.com.streaming.modelo.Musica;
import br.com.streaming.modelo.Playlist;
import br.com.streaming.modelo.Usuario;
import br.com.streaming.modelo.UsuarioFree;
import br.com.streaming.modelo.UsuarioPremium;
import br.com.streaming.servico.GeradorRecomendacoes;

import java.util.ArrayList;
import java.util.List;

public class StreamingMusica {

    public static void main(String[] args) {

        List<Musica> catalogo = new ArrayList<>();

        Musica musica1 = new Musica("Bohemian Rhapsody", "Queen", 354, "Rock");
        Musica musica2 = new Musica("Billie Jean", "Michael Jackson", 293, "Pop");
        Musica musica3 = new Musica("Smells Like Teen Spirit", "Nirvana", 301, "Rock");

        catalogo.add(musica1);
        catalogo.add(musica2);
        catalogo.add(musica3);

        Usuario usuarioFree = new UsuarioFree("João", "joao@email.com");
        UsuarioPremium usuarioPremium =
                new UsuarioPremium("Maria", "maria@email.com", "Anual");

        usuarioFree.ouvirMusica(musica1);
        usuarioPremium.ouvirMusica(musica2);

        Playlist playlist = new Playlist("Favoritas");
        playlist.adicionarMusica(musica1);
        playlist.adicionarMusica(musica3);

        usuarioPremium.adicionarPlaylist(playlist);

        usuarioPremium.exibirPlaylists();
        playlist.reproduzir();

        usuarioPremium.baixar(musica1);
        usuarioPremium.listarDownloads();

        GeradorRecomendacoes gerador = new GeradorRecomendacoes();

        System.out.println("\n--- Recomendações Rock ---");
        for (Musica musica : gerador.recomendarPorGenero(catalogo, "Rock")) {
            musica.exibirDetalhes();
        }

        System.out.println("\nSistema executado com sucesso.");
    }
}
