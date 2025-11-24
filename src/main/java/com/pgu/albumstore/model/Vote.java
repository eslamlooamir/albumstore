package com.pgu.albumstore.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Table(name = "TBL_VOTE")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Vote {
    @Id
    @GeneratedValue
    private long id;
    @Temporal(TemporalType.DATE)
    @Column(name = "")
    private Date voteDate;



    @ManyToOne
    @JoinColumn(name = "user_id")

    private User user;

    @ManyToOne
    @JoinColumn(name = "album_id")
    private Album album;

}
