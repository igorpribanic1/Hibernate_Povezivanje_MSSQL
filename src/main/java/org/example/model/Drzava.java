package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name="Drzava", schema="dbo")
public class Drzava {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="IDDrzava")
    private Long id;
    @Column(name="Naziv")
    private String naziv;

    public Drzava() {
    }

    public Drzava(String naziv) {
        this.naziv = naziv;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
}
