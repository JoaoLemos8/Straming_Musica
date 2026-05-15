package br.com.streaming.servico;

import br.com.streaming.modelo.Musica;

import java.util.ArrayList;
import java.util.List;

public class GeradorRecomendacoes {

    public List<Musica> recomendarPorGenero(List<Musica> musicas, String genero) {
        List<Musica> recomendadas = new ArrayList<>();

        for (Musica musica : musicas) {
            if (musica.getGenero().equalsIgnoreCase(genero)) {
                recomendadas.add(musica);
            }
        }

        return recomendadas;
    }
}
