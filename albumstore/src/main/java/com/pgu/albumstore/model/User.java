package com.pgu.albumstore.model;


import lombok.*;

import javax.persistence.*;
import java.util.Date;
import java.util.Set;


@Table(name = "TBL_USER")

@Entity(name = "User")
@Getter
@Setter

@NoArgsConstructor
@AllArgsConstructor
@Access(value=AccessType.FIELD)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "user_id")
    private long id;
    @Column(name="username",nullable = false,unique = true)
    private String username;
    @Column(name = "password",nullable = false,unique = false)
    private String password;
    @ManyToMany()
    @JoinTable(name="users_role",joinColumns = @JoinColumn(name = "user_id",
            insertable = false, updatable = false),inverseJoinColumns = @JoinColumn(name = "role_id"
    )

    )

    private Set<Role> roleSet;
@OneToMany(mappedBy = "user")
    private Set<Invoice> invoices;

@OneToMany(mappedBy = "user")
private Set<Vote> votes;

    @Temporal(TemporalType.DATE)
    @Column(name = "lastvotedate")
    private Date lastvotedate;


}
