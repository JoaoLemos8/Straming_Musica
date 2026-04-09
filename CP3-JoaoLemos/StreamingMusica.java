import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {
    static ArrayList<Musica> todasAsMusicas = new ArrayList<>();
    static Usuario usuarioPrincipal = new Usuario();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        usuarioPrincipal.setNome("Usuário Logado");
        adicionarMusicasTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\nAté logo!");
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING DE MÚSICA ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar todas as músicas");
        System.out.println("3. Buscar música");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Exibir estatísticas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    public static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1: cadastrarMusica(); break;
            case 2: listarTodas(); break;
            case 3: buscarMusica(); break;
            case 4: criarPlaylist(); break;
            case 5: gerenciarPlaylists(); break;
            case 6: exibirEstatisticasGerais(); break;
            case 0: break;
            default: System.out.println("Opção inválida.");
        }
    }

    public static void cadastrarMusica() {
        try {
            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Artista: ");
            String artista = scanner.nextLine();

            System.out.print("Duração (segundos): ");
            int duracao = Integer.parseInt(scanner.nextLine());

            System.out.print("Gênero: ");
            String genero = scanner.nextLine();

            Musica m = new Musica(titulo, artista, duracao, genero);
            todasAsMusicas.add(m);

            System.out.println("Música cadastrada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar música: " + e.getMessage());
        }
    }

    public static void listarTodas() {
        System.out.println("\n--- TODAS AS MÚSICAS ---");

        if (todasAsMusicas.isEmpty()) {
            System.out.println("Banco de dados vazio.");
            return;
        }

        for (int i = 0; i < todasAsMusicas.size(); i++) {
            System.out.print(i + ". ");
            todasAsMusicas.get(i).exibir();
        }
    }

    public static void buscarMusica() {
        System.out.print("\nBusca (título ou artista): ");
        String busca = scanner.nextLine();

        boolean achou = false;

        for (Musica m : todasAsMusicas) {
            if (m.contemTitulo(busca) || m.contemArtista(busca)) {
                m.exibir();
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nada encontrado.");
        }
    }

    public static void criarPlaylist() {
        try {
            System.out.print("Nome da playlist: ");
            String nome = scanner.nextLine();
            usuarioPrincipal.criarPlaylist(nome);
            System.out.println("Playlist criada!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void gerenciarPlaylists() {
        if (usuarioPrincipal.getPlaylists().isEmpty()) {
            System.out.println("Nenhuma playlist criada.");
            return;
        }

        usuarioPrincipal.listarPlaylists();

        System.out.println("\n[1] Adicionar Música | [2] Remover Música | [3] Ver Detalhes | [0] Voltar");
        int acao = lerOpcao();
        if (acao == 0) return;

        System.out.print("Selecione o número da playlist: ");
        Playlist p = usuarioPrincipal.getPlaylist(lerOpcao());

        if (p == null) {
            System.out.println("Playlist inválida.");
            return;
        }

        try {
            if (acao == 1) {
                listarTodas();
                System.out.print("Número da música: ");
                int index = lerOpcao();

                if (index < 0 || index >= todasAsMusicas.size()) {
                    System.out.println("Índice inválido.");
                    return;
                }

                p.adicionarMusica(todasAsMusicas.get(index));
                System.out.println("Música adicionada!");

            } else if (acao == 2) {
                p.listarMusicas();
                System.out.print("Número da música: ");
                p.removerMusica(lerOpcao());
                System.out.println("Música removida!");

            } else if (acao == 3) {
                p.listarMusicas();
                System.out.println("Tempo total: " + formatarTempo(p.getDuracaoTotal()));
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void exibirEstatisticasGerais() {
        System.out.println("\n=== ESTATÍSTICAS ===");

        int total = 0;
        for (Musica m : todasAsMusicas) {
            total += m.getDuracaoSegundos();
        }

        System.out.println("Total de músicas: " + todasAsMusicas.size());
        System.out.println("Tempo total: " + formatarTempo(total));
    }

    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    public static String formatarTempo(int seg) {
        return (seg / 60) + ":" + String.format("%02d", seg % 60);
    }

    public static void adicionarMusicasTeste() {
        try {
            todasAsMusicas.add(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
            todasAsMusicas.add(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
        } catch (Exception e) {
            System.out.println("Erro ao carregar músicas de teste.");
        }
    }
}