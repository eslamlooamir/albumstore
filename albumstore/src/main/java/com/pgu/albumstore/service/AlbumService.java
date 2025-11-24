package com.pgu.albumstore.service;



import com.pgu.albumstore.model.Album;


import java.util.List;

public interface AlbumService {
    Album saveAlbum(Album singer);
    List<Album> getAllAlbum();
    Album getAlbumById(Long id);
}
