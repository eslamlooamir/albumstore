package com.pgu.albumstore.service;

import com.pgu.albumstore.dao.SingerRepository;
import com.pgu.albumstore.model.Singer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SingerServiceImpl implements SingerService {

    @Autowired
    private SingerRepository singerDao;
    @Override
    public List<Singer> getAllSingers() {
        return singerDao.findAll();
    }

    @Override
    public void addSinger(String fname, String lname, String nickname) {
        Singer singer = new Singer();
        singer.setFirstname(fname);
        singer.setLastname(lname);
        singer.setNickname(nickname);
        singerDao.save(singer);
    }

    @Override
    public Singer getSingerById(Long id) {
        return singerDao.findSingerById(id);
    }
}
