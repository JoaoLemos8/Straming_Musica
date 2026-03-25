public class Musica {
    String titulo;
    String artista;
    int duracaoSegundos;
    String genero;

    void exibir() {
        System.out.printf("Título: %s | Artista: %s | Duração: %s | Gênero: %s\n",
                this.titulo, this.artista, this.getDuracaoFormatada(), this.genero);
    }

    String getDuracaoFormatada() {
        int min = this.duracaoSegundos / 60;
        int seg = this.duracaoSegundos % 60;
        return String.format("%d:%02d", min, seg);
    }

    boolean contemTitulo(String busca) {
        return this.titulo.toLowerCase().contains(busca.toLowerCase());
    }

    boolean contemArtista(String busca) {
        return this.artista.toLowerCase().contains(busca.toLowerCase());
    }
}