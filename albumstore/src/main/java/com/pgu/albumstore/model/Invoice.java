package com.pgu.albumstore.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Set;

@Table(name = "TBL_INVOICE")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Invoice {
    @Id
    @GeneratedValue

    @Column(name = "invoice_id")
    private long id;
    @Column(name = "number")
    private Integer number;
    @ManyToOne
    @JoinColumn(name = "user_id")

    private User user;
    @ManyToMany(mappedBy = "invoices")
    private Set<Album> albums;

}
