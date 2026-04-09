public class Musica {
    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private String genero;

    private static final String[] GENEROS_VALIDOS = {
        "Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"
    };

    // Construtor padrão
    public Musica() {}

    // Construtor parametrizado
    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracaoSegundos(duracaoSegundos);
        setGenero(genero);
    }

    // GETTERS
    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracaoSegundos() { return duracaoSegundos; }
    public String getGenero() { return genero; }

    // SETTERS COM VALIDAÇÃO
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("Título inválido");
        this.titulo = titulo.trim();
    }

    public void setArtista(String artista) {
        if (artista == null || artista.trim().isEmpty())
            throw new IllegalArgumentException("Artista inválido");
        this.artista = artista.trim();
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos <= 0 || duracaoSegundos >= 3600)
            throw new IllegalArgumentException("Duração deve ser entre 1 e 3599 segundos");
        this.duracaoSegundos = duracaoSegundos;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty())
            throw new IllegalArgumentException("Gênero inválido");

        for (String g : GENEROS_VALIDOS) {
            if (g.equalsIgnoreCase(genero.trim())) {
                this.genero = g;
                return;
            }
        }

        throw new IllegalArgumentException("Gênero inválido. Use: Pop, Rock, Jazz, Eletrônica, Hip-Hop ou Clássica");
    }

    // MÉTODOS AUXILIARES
    public void exibir() {
        System.out.println(titulo + " - " + artista + " | " + genero + " | " + formatarTempo());
    }

    public boolean contemTitulo(String busca) {
        return busca != null && titulo.toLowerCase().contains(busca.toLowerCase());
    }

    public boolean contemArtista(String busca) {
        return busca != null && artista.toLowerCase().contains(busca.toLowerCase());
    }

    private String formatarTempo() {
        return (duracaoSegundos / 60) + ":" + String.format("%02d", duracaoSegundos % 60);
    }
}