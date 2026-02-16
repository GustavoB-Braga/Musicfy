package br.com.mycompany.musics.main;

import br.com.mycompany.musics.model.Artista;
import br.com.mycompany.musics.model.Musica;
import br.com.mycompany.musics.model.TipoArtista;
import br.com.mycompany.musics.repository.ArtistaRepository;
import br.com.mycompany.musics.repository.MusicaRepository;
import br.com.mycompany.musics.service.IAService;

import java.util.*;

public class Main {
    private Scanner sc = new Scanner(System.in);
    private ArtistaRepository artistaRepository;
    private MusicaRepository musicaRepository;
    private IAService iaService;
    private List<Artista> listaArtistas = new ArrayList<>();



    public Main(ArtistaRepository artistaRepository, MusicaRepository musicaRepository, IAService iaService) {
        this.artistaRepository = artistaRepository;
        this.musicaRepository = musicaRepository;
        this.iaService = iaService;
    }

    public void showMenu() {
        var option = -1;

        while (option != 0) {
            var menu = """
                    
                    --- MÚSICFY --
                    
                    1 - Cadastrar artista
                    2 - Cadastrar música
                    3 - Buscar música pelo nome do artista
                    4 - Buscar dados sobre um artista(IA)
                    
                    0 - Sair
                    
                    
                    Selecione uma das opções: 
                    """;

            System.out.println(menu);
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    cadastrarArtista();
                    break;
                case 2:
                    cadastrarMusica();
                    break;
                case 3:
                    listarMusicaPorArtista();
                    break;
                case 4:
                    buscarDadosSobreArtista();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    public void cadastrarArtista() {
        System.out.println("Digite o nome do artista: ");
        var nome = sc.nextLine();
        System.out.println("Qual o tipo de composição do artista: (Solo, Dupla ou Banda)");
        var tipoArtista = sc.nextLine();

        Artista artista = new Artista(nome, TipoArtista.escolhendoTipo(tipoArtista));
        artistaRepository.save(artista);
    }

    public void cadastrarMusica() {
        System.out.println("Digite o nome da música: ");
        var nome = sc.nextLine();

        System.out.println("Qual álbum pertence: ");
        var album = sc.nextLine();

        System.out.println("A música pertence a qual desses artistas: ");
        listaArtistas = artistaRepository.findAll();
        listaArtistas.forEach(a -> System.out.println("Artista: " + a.getNome()));

        var artista = sc.nextLine();
        Optional<Artista> artistaEncontrado = artistaRepository.findByNomeIgnoreCase(artista);
        if (artistaEncontrado.isPresent()) {
            Musica musica = new Musica(nome, album, artistaEncontrado.get());
            musicaRepository.save(musica);
        } else {
            System.out.println("Artista não encontrado!");
        }

    }

    public void listarMusicaPorArtista() {
        listaArtistas = artistaRepository.findAll();
        if (listaArtistas.isEmpty()){
            System.out.println("Lista vazia...");
            return;
        }
        System.out.println("◄-- ♪♪♫ Lista de artistas disponíveis ♫♪♪ --►");
        listaArtistas.forEach(System.out::println);

        System.out.println("Digite o nome do artista para listar as músicas: ");
        var nomeArtista = sc.nextLine();
        var musicaBuscada = musicaRepository.listarMusicasPorArtista(nomeArtista);

        if (musicaBuscada.isEmpty()) {
            System.out.println("Nenhuma música encontrada para esse artista.");
            return;
        }

        System.out.println("🎶 Músicas feitas por: " + musicaBuscada.get(0).getArtista().getNome() + " 🎶");
        musicaBuscada.stream()
                .sorted(Comparator.comparing(Musica::getAlbum))
                .forEach(m -> System.out.printf("|Música: %s - Álbum: %s\n",
                        m.getNome(), m.getAlbum()));
    }

    public void buscarDadosSobreArtista(){
        System.out.println("Sobre qual artista deseja pesquisar?");
        var nomeArtista = sc.nextLine();
        var descricao = iaService.gerarDescricaoArtista(nomeArtista);
        System.out.println(descricao);
    }
}
