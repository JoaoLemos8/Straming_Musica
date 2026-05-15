package br.com.streaming.modelo;

import br.com.streaming.servico.Baixavel;

import java.util.ArrayList;
import java.util.List;

public class UsuarioPremium extends Usuario implements Baixavel {

    private String plano;
    private List<Musica> downloads;

    public UsuarioPremium(String nome, String email, String plano) {
        super(nome, email);
        this.plano = plano;
        this.downloads = new ArrayList<>();
    }

    @Override
    public void ouvirMusica(Musica musica) {
        System.out.println("[ÁUDIO HD]");
        super.ouvirMusica(musica);
    }

    @Override
    public void baixar(Musica musica) {
        downloads.add(musica);
        System.out.println("Download realizado: " + musica.getNome());
    }

    @Override
    public void removerDownload(Musica musica) {
        downloads.remove(musica);
    }

    @Override
    public boolean estaBaixada(Musica musica) {
        return downloads.contains(musica);
    }

    @Override
    public int getTamanhoBaixados() {
        return downloads.size();
    }

    public void listarDownloads() {
        System.out.println("\n--- Downloads Offline ---");

        for (Musica musica : downloads) {
            System.out.println(musica.getNome());
        }
    }

    public String getPlano() {
        return plano;
    }
}
