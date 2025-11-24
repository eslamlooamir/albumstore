package com.pgu.albumstore.service;


import com.pgu.albumstore.dao.VoteRepository;
import com.pgu.albumstore.model.Vote;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoteServiceImpl implements VoteService{
    @Autowired
    private VoteRepository voteRepository;
    @Override
    public Vote saveVote(Vote vote) {
        return voteRepository.save(vote);
    }
}
