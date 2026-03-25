import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {
    static ArrayList<Musica> todasAsMusicas = new ArrayList<>();
    static Usuario usuarioPrincipal = new Usuario();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        usuarioPrincipal.nome = "Usuário Logado";
        adicionarMusicasTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n🎵 Até logo!");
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
            case 4: 
                System.out.print("Nome da nova playlist: ");
                usuarioPrincipal.criarPlaylist(scanner.nextLine());
                break;
            case 5: gerenciarPlaylists(); break;
            case 6: exibirEstatisticasGerais(); break;
            case 0: break;
            default: System.out.println("Opção inválida.");
        }
    }

    public static void cadastrarMusica() {
        Musica m = new Musica();
        System.out.print("Título: "); m.titulo = scanner.nextLine();
        System.out.print("Artista: "); m.artista = scanner.nextLine();
        System.out.print("Duração (segundos): "); 
        try {
            m.duracaoSegundos = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) { m.duracaoSegundos = 0; }
        System.out.print("Gênero: "); m.genero = scanner.nextLine();
        
        todasAsMusicas.add(m);
        System.out.println("✅ Música cadastrada!");
    }

    public static void listarTodas() {
        System.out.println("\n--- TODAS AS MÚSICAS ---");
        if (todasAsMusicas.isEmpty()) {
            System.out.println("Banco de dados vazio.");
        } else {
            for (int i = 0; i < todasAsMusicas.size(); i++) {
                System.out.print(i + ". ");
                todasAsMusicas.get(i).exibir();
            }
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
        if (!achou) System.out.println("Nada encontrado.");
    }

    public static void gerenciarPlaylists() {
        usuarioPrincipal.listarPlaylists();
        if (usuarioPrincipal.playlists.isEmpty()) return;

        System.out.println("\n[1] Adicionar Música | [2] Remover Música | [3] Ver Detalhes | [0] Voltar");
        int acao = lerOpcao();
        if (acao == 0) return;

        System.out.print("Selecione o número da playlist: ");
        Playlist p = usuarioPrincipal.getPlaylist(lerOpcao());

        if (p != null) {
            if (acao == 1) {
                listarTodas();
                System.out.print("Número da música para adicionar: ");
                int indexMusica = lerOpcao();
                if (indexMusica >= 0 && indexMusica < todasAsMusicas.size()) {
                    p.adicionarMusica(todasAsMusicas.get(indexMusica));
                }
            } else if (acao == 2) {
                p.listarMusicas();
                System.out.print("Número da música para remover: ");
                p.removerMusica(lerOpcao());
            } else if (acao == 3) {
                p.listarMusicas();
                System.out.println("Tempo Total: " + formatarTempo(p.getDuracaoTotal()));
            }
        }
    }

    public static void exibirEstatisticasGerais() {
        System.out.println("\n=== ESTATÍSTICAS ===");
        int total = 0;
        for (Musica m : todasAsMusicas) total += m.duracaoSegundos;
        System.out.println("Músicas no sistema: " + todasAsMusicas.size());
        System.out.println("Tempo total: " + formatarTempo(total));
    }

    public static int lerOpcao() {
        try { return Integer.parseInt(scanner.nextLine()); } catch (Exception e) { return -1; }
    }

    public static String formatarTempo(int seg) {
        return (seg / 60) + ":" + String.format("%02d", (seg % 60));
    }

    public static void adicionarMusicasTeste() {
        Musica m1 = new Musica(); m1.titulo = "Bohemian Rhapsody"; m1.artista = "Queen"; m1.duracaoSegundos = 354; m1.genero = "Rock";
        todasAsMusicas.add(m1);
        Musica m2 = new Musica(); m2.titulo = "Billie Jean"; m2.artista = "Michael Jackson"; m2.duracaoSegundos = 293; m2.genero = "Pop";
        todasAsMusicas.add(m2);
    }
}