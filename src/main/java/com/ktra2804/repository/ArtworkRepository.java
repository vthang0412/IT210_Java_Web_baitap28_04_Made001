package com.ktra2804.repository;

import com.ktra2804.entity.Artwork;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
    Page<Artwork> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase
            (String title, String artist, Pageable pageable);
}
