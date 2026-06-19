package giuliaciampa;

import giuliaciampa.DAO.CatalogoDAO;
import giuliaciampa.DAO.PrestitoDAO;
import giuliaciampa.DAO.UtenteDAO;
import giuliaciampa.entities.*;
import giuliaciampa.exceptions.YearNotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {
    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u4-w3-d5-project");

    public static void main(String[] args) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();

        //1.AGGIUNTA UN ELEMENTO AL CATALOGO
        CatalogoDAO cd = new CatalogoDAO(entityManager);
        Libro theLordOfTheRings = new Libro("9780618640157", "The Lord of the Rings", 1954, 1216, "William Morrow Paperbacks", "fantasy");

        Rivista theNationalGeograpghic = new Rivista("9780618640157", "The National Geographic", 2022, 350, Periodicita.MENSILE);

        Libro iPromessiSposi = new Libro("9788804811671", "I Promessi Sposi", 1840, 756, "Alessandro Manzoni", "romanzo storico");

        Libro cuore = new Libro("978880478482", "Cuore", 2024, 368, "Edmondo De Amicis", "narrativa");

//        cd.save(theNationalGeograpghic);
//        cd.save(theLordOfTheRings); stesso isbn

        //2.RIMOZIONE ELEMENTO TRAMITE ISBN

        //cd.findByIsbnAndRemove("9780618640157");

        //3. TROVA PER ISBN
        //cd.save(theLordOfTheRings);
        //Catalogo libroDalDB = cd.findByIsbn("9780618640157");

        //4. RICERCA PER ANNO PUBBLICAZIONE
        try {
            cd.findByYear(2022);
            cd.findByYear(2019);
        } catch (YearNotFoundException e) {
            System.out.println("L'anno inserito non è stato trovato");
        }

        //5. RICERCA PER AUTORE

        cd.findByAuthor("William Morrow Paperbacks");
        cd.findByAuthor("Giovanni Pascoli");

        //6. RICERCA PER TITOLO O PARTE DI ESSO
        cd.findByTitleOrPartOfIt("signore");
        cd.findByTitleOrPartOfIt("lord");

        //7. RICERCA DEGLI ELEMENTI ATTUALMENTE IN PRESTITO DATO UN NUMERO DI TESSERA UTENTE
        UtenteDAO ud = new UtenteDAO(entityManager);
        PrestitoDAO pd = new PrestitoDAO(entityManager);

        Utente gianluca = new Utente("Gianluca", "Rossi", "TESSERA-001");
        Utente gianlucaDalDB = ud.findByTessera("TESSERA-001");

        Catalogo libroDalDB2 = cd.findByIsbn("9788804811671");

        //cd.save(iPromessiSposi);


        if (gianlucaDalDB != null && libroDalDB2 != null) {
            Prestito prestitoGianluca = new Prestito(libroDalDB2, gianlucaDalDB, LocalDate.of(2026, 6, 17));
            pd.save(prestitoGianluca);
            System.out.println("Prestito salvato correttamente!");
        } else {
            System.out.println("Impossibile creare il prestito: utente o libro non trovati.");
        }

        pd.attualmenteInPrestito("TESSERA-001");


        //8. PRESTITI SCADUTI E NON ANCORA RESTITUITI

        Catalogo cuoreDalDB = cd.findByIsbn("978880478482");

        Utente Alberto = new Utente("Alberto", "Testa", "TESSERA-002");
        Utente albertoDalDB = ud.findByTessera("TESSERA-002");

        if (cuoreDalDB != null && albertoDalDB != null) {
            Prestito prestitoAlberto = new Prestito(cuoreDalDB, albertoDalDB, LocalDate.of(2026, 3, 5));
            System.out.println("Prestito scaduto registrato con successo!");
        } else {
            System.out.println("Errore: Impossibile creare il prestito, libro o utente non trovati.");
        }
        pd.findPrestitiScaduti();
    }

}



