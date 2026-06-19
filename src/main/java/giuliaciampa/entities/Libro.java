package giuliaciampa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "libri")
public class Libro extends Catalogo {

    //ATTRIBUTI
    @Column(nullable = false, length = 30)
    private String autore;

    @Column(length = 30)
    private String genere;

    //COSTRUTTORE

    public Libro(String codiceISBN, String titolo, LocalDate annoPubblicazione, int numeroPagine, String autore, String genere) {
        super(codiceISBN, titolo, annoPubblicazione, numeroPagine);

        this.autore = autore;
        this.genere = genere;
    }

    //COSTRUTTORE VUOTO
    public Libro() {
    }

    //GETTER E SETTER

    public String getAutore() {
        return autore;
    }

    public String getGenere() {
        return genere;
    }

    //TOSTRING

    @Override
    public String toString() {
        return "Libro{" +
                "codiceISBN='" + getCodiceISBN() + '\'' +
                ", titolo='" + getTitolo() + '\'' +
                ", annoPubblicazione=" + getAnnoPubblicazione() +
                ", numeroPagine=" + getNumeroPagine() +
                ", autore='" + autore + '\'' +
                ", genere='" + genere + '\'' +
                '}';
    }
}
