package com.pgu.albumstore.dao;

import com.pgu.albumstore.model.Singer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SingerRepository extends JpaRepository<Singer, Long> {
    Singer findSingerById(long id);

}
