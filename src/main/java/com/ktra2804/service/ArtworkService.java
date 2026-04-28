package com.ktra2804.service;

import com.ktra2804.entity.Artwork;
import com.ktra2804.repository.ArtworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class ArtworkService {
    @Autowired
    private ArtworkRepository repo;

    public Page<Artwork> getAll(int page){
        return repo.findAll(PageRequest.of(page,5));
    }

    public Page<Artwork> search(String keyword, int page){
        return repo.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(
                keyword, keyword, PageRequest.of(page,5)
        );
    }
    public Artwork findById(Long id){
        return repo.findById(id).orElse(null);
    }
    public void save(Artwork artwork){
        repo.save(artwork);
    }
    public void deleteById(Long id){
        repo.deleteById(id);
    }
}
