package com.pgu.albumstore.model;

import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import javax.persistence.*;
import java.util.Date;
import java.util.Set;

@Table(name = "TBL_ALBUM")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Album {
    @Id
    @GeneratedValue
    @Column(name = "album_id")
    private long id;
    private String albumname;
    @Column(name = "release_date")
    @Temporal(TemporalType.DATE)
    private Date albumreleasedate;
    @Column(name="genere")
    @Enumerated(EnumType.STRING)
    private Genere genere;
    @Column(name = "price")
    private double price;
    @ManyToOne
    @JoinColumn(name = "singer_id")
    private Singer singer;
    @OneToMany(mappedBy = "album")
    private Set<Vote> votes;


    @Column(name="counter")
    @ColumnDefault("0")
    private int counter;
    @Transient
    private int number;
    @Column
    private String sample;
    @ManyToMany
    @JoinTable(name="albums_invoice",joinColumns = @JoinColumn(name = "album_id",
            insertable = false, updatable = false),inverseJoinColumns = @JoinColumn(name = "invoice_id"))
    private Set<Invoice> invoices;



}
