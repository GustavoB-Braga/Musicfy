package br.com.mycompany.musics;

import br.com.mycompany.musics.main.Main;
import br.com.mycompany.musics.repository.ArtistaRepository;
import br.com.mycompany.musics.repository.MusicaRepository;
import br.com.mycompany.musics.service.IAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MusicsApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(MusicsApplication.class, args);
	}

    @Autowired
    private ArtistaRepository artistaRepository;
    @Autowired
    private MusicaRepository musicaRepository;
    @Autowired
    private IAService iaService;

    @Override
    public void run(String... args) throws Exception {
        Main main = new Main(artistaRepository, musicaRepository, iaService);
        main.showMenu();
    }
}
