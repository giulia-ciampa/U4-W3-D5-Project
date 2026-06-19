package giuliaciampa.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "catalogo")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipologia")

public class Catalogo {

    //ATTRIBUTI

    @Id
    @GeneratedValue
    @Column(name = "id_catalogo", nullable = false, unique = true)
    private UUID id;

    @Column(name = "codice_ISBN", nullable = false, unique = true, length = 13)
    private String codiceISBN;

    @Column(nullable = false)
    private String titolo;

    @Column(name = "anno_pubblicazione")
    private LocalDate annoPubblicazione;

    @Column(name = "numero_pagine")
    private int numeroPagine;

    //COSTRUTTORE

    public Catalogo(String codiceISBN, String titolo, LocalDate annoPubblicazione, int numeroPagine) {
        this.codiceISBN = codiceISBN;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.numeroPagine = numeroPagine;
    }

    //COSTRUTTORE VUOTO

    protected Catalogo() {
    }

    //GETTER E SETTER

    public UUID getId() {
        return id;
    }

    public String getCodiceISBN() {
        return codiceISBN;
    }

    public String getTitolo() {
        return titolo;
    }

    public LocalDate getAnnoPubblicazione() {
        return annoPubblicazione;
    }

    public int getNumeroPagine() {
        return numeroPagine;
    }

    //TOSTRING

    @Override
    public String toString() {
        return "Catalogo{" +
                "id=" + id +
                ", codiceISBN='" + getCodiceISBN() + '\'' +
                ", titolo='" + getTitolo() + '\'' +
                ", annoPubblicazione=" + getAnnoPubblicazione() +
                ", numeroPagine=" + getNumeroPagine() +
                '}';
    }
}
