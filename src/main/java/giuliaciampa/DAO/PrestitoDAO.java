package giuliaciampa.DAO;

import giuliaciampa.entities.Prestito;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.time.LocalDate;
import java.util.List;

public class PrestitoDAO {
    //ATTRIBUTO
    private final EntityManager entityManager;

    //COSTRUTTORE
    public PrestitoDAO(EntityManager em) {
        this.entityManager = em;
    }

    //METODO SAVE
    public void save(Prestito nuovoPrestito) {

        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.persist(nuovoPrestito);
        transaction.commit();
        System.out.println(nuovoPrestito + "aggiunto!");
    }

    //7.RICERCA DEGLI ELEMENTI ATTUALMENTE IN PRESTITO DATO UN NUMERO DI TESSERA UTENTE

    public List<Prestito> attualmenteInPrestito(String numeroTessera) {
        TypedQuery<Prestito> query = this.entityManager.createQuery("SELECT p FROM Prestito p WHERE p.utente.numeroTessera = :tessera AND p.dataRestituzioneEffettiva IS NULL", Prestito.class);
        query.setParameter("tessera", numeroTessera);

        List<Prestito> prestitiAttivi = query.getResultList();

        if (prestitiAttivi.isEmpty()) {
            System.out.println("Nessun prestito attivo registrato per il numero tessera: " + numeroTessera);
        } else {
            System.out.println("attualmente sono in prestito " + prestitiAttivi);
        }

        return prestitiAttivi;
    }

    //8. PRESTITI SCADUTI NON ANCORA RESTITUITO
    public List<Prestito> findPrestitiScaduti() {
        TypedQuery<Prestito> query = this.entityManager.createQuery(
                "SELECT p FROM Prestito p WHERE p.dataRestituzioneEffettiva IS NULL AND p.dataRestituzionePrevista < :oggi",
                Prestito.class
        );
        query.setParameter("oggi", LocalDate.now());
        List<Prestito> prestitiScaduti = query.getResultList();
        
        return prestitiScaduti;
    }
}


// 7. RICERCA DEGLI ELEMENTI ATTUALMENTE IN PRESTITO DATO UN NUMERO DI TESSERA UTENTE


