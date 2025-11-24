package com.pgu.albumstore.service;

import com.pgu.albumstore.model.Singer;

import java.util.List;

public interface SingerService {
   List<Singer> getAllSingers();

   void addSinger(String fname,String lname,String nickname);

    Singer getSingerById(Long id);
}
