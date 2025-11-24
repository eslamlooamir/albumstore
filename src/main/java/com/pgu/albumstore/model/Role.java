package com.pgu.albumstore.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Set;

@Table(name = "TBL_ROLE")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Role {
    @Id
    @Column(name="role_id")
    @GeneratedValue
    private long id;
    @Column(name = "role_name",nullable = false,unique = true)
    private String name;
    @ManyToMany(mappedBy = "roleSet")
   private Set<User> userSet;

}
