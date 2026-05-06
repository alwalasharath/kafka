package com.sharath.springboot.pojo;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "wikimedia_recentchange")
@Data
public class Wikimedia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 5000)
    @Lob
    private String wikiEventData;

    public Wikimedia() {}

    public Wikimedia(String wikiEventData) {
        this.wikiEventData = wikiEventData;
    }

    // getters & setters
}