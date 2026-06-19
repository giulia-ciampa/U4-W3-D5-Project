package giuliaciampa.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "riviste")

public class Rivista extends Catalogo {
    //ATTRIBUTO
    @Enumerated(EnumType.STRING)
    @Column(name = "periodicità", nullable = false)
    private Periodicita periodicita;

    //COSTRUTTORE

    public Rivista(String codiceISBN, String titolo, LocalDate annoPubblicazione, int numeroPagine, Periodicita periodicita) {
        super(codiceISBN, titolo, annoPubblicazione, numeroPagine);

        this.periodicita = periodicita;

    }

    //COSTRUTTORE VUOTO

    public Rivista() {
    }

    //TOSTRING

    @Override
    public String toString() {
        return "Rivista{" +
                "codiceISBN='" + getCodiceISBN() + '\'' +
                ", titolo='" + getTitolo() + '\'' +
                ", annoPubblicazione=" + getAnnoPubblicazione() +
                ", numeroPagine=" + getNumeroPagine() +
                ", periodicita=" + periodicita +
                '}';
    }
}
