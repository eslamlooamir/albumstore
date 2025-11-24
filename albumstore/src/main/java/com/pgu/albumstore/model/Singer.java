package com.pgu.albumstore.model;


import lombok.*;

import javax.persistence.*;
import java.util.Set;

@Table(name = "TBL_SINGER")
@Setter
@Getter

@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Singer {
    @Id
    @GeneratedValue
    @Column(name = "singer_id")
    private long id;
    @Column(name="firstname",unique = false)
    private String firstname;
    @Column(name="lastname",unique = false,nullable = false)
    private String lastname;
    @Column(name="nickname",unique = true,nullable = false)
    private String nickname;
    @OneToMany(mappedBy = "singer")
    private Set<Album> albums;
    @Override
    public String toString() {
        return "Singer{" +
                "id=" + id +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", nickname='" + nickname + '\'' +

                '}';
    }
}
