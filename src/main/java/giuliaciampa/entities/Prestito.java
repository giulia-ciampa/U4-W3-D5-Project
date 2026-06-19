package giuliaciampa.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "prestiti")

public class Prestito {
    //ATTRIBUTI

    @Id
    @GeneratedValue
    @Column(name = "id_prenotazioni", unique = true, nullable = false)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "id_catalogo", nullable = false)
    private Catalogo catalogo;

    @ManyToOne
    @JoinColumn(name = "id_utente", nullable = false)
    private Utente utente;

    @Column(name = "data_inizio_prestito", nullable = false)
    private LocalDate dataInizioPrestito;

    @Column(name = "data_restituzione_prevista", nullable = false)
    private LocalDate dataRestituzionePrevista;

    @Column(name = "data_restituzione_effettiva")
    private LocalDate dataRestituzioneEffettiva;

    //COSTRUTTORE

    public Prestito(Catalogo catalogo, Utente utente, LocalDate dataInizioPrestito) {

        this.catalogo = catalogo;
        this.utente = utente;
        this.dataInizioPrestito = dataInizioPrestito;
        this.dataRestituzionePrevista = dataInizioPrestito.plusDays(30);
    }

    //COSTRUTTORE VUOTO
    protected Prestito() {
    }

    //GETTER E SETTER

    public UUID getId() {
        return id;
    }

    public Catalogo getCatalogo() {
        return catalogo;
    }

    public Utente getUtente() {
        return utente;
    }

    public LocalDate getDataInizioPrestito() {
        return dataInizioPrestito;
    }

    public LocalDate getDataRestituzionePrevista() {
        return dataRestituzionePrevista;
    }

    public void setDataRestituzioneEffettiva(LocalDate dataRestituzioneEffettiva) {
        this.dataRestituzioneEffettiva = dataRestituzioneEffettiva;
    }

    //TOSTRING
    @Override
    public String toString() {
        return "Prestito{" +
                "id=" + id +
                ", catalogo=" + catalogo +
                ", utente=" + utente +
                ", dataInizioPrestito=" + dataInizioPrestito +
                ", dataRestituzionePrevista=" + dataRestituzionePrevista +
                ", dataRestituzioneEffettiva=" + dataRestituzioneEffettiva +
                '}';
    }
}
