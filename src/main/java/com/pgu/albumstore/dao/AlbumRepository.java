package com.pgu.albumstore.dao;


import com.pgu.albumstore.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlbumRepository extends JpaRepository<Album,Long> {
    public abstract Album findAlbumById(Long id);


}
