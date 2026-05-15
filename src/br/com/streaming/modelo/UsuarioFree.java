package br.com.streaming.modelo;

public class UsuarioFree extends Usuario {

    private int reproducoes;

    public UsuarioFree(String nome, String email) {
        super(nome, email);
    }

    @Override
    public void ouvirMusica(Musica musica) {
        reproducoes++;

        if (reproducoes % 3 == 0) {
            System.out.println("[ANÚNCIO] Assine o plano Premium.");
        }

        super.ouvirMusica(musica);
    }
}
