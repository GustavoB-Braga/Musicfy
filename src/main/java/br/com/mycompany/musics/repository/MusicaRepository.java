package br.com.mycompany.musics.repository;

import br.com.mycompany.musics.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    @Query("SELECT m from Artista a JOIN a.musicas m WHERE a.nome ILIKE %:nomeArtista%")
    List<Musica> listarMusicasPorArtista(String nomeArtista);
}
