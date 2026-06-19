package giuliaciampa.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "utenti")

public class Utente {
    //ATTRIBUTI

    @Id
    @GeneratedValue
    @Column(name = "id_utenti", unique = true, nullable = false)
    private UUID id;

    @Column(nullable = false, length = 20)
    private String nome;

    @Column(nullable = false, length = 20)
    private String cognome;

    @Column(name = "numero_tessera", length = 16, unique = true, nullable = false)
    private String numeroTessera;

    //COSTRUTTORE

    public Utente(String nome, String cognome, String numeroTessera) {
        this.nome = nome;
        this.cognome = cognome;
        this.numeroTessera = numeroTessera;
    }

    //COSTRUTTORE VUOTO

    protected Utente() {
    }

    //GETTER E SETTER

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getNumeroTessera() {
        return numeroTessera;
    }

    //TOSTRING

    @Override
    public String toString() {
        return "Utente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", numeroTessera=" + numeroTessera +
                '}';
    }
}
