package giuliaciampa.DAO;

import giuliaciampa.entities.Catalogo;
import giuliaciampa.entities.Libro;
import giuliaciampa.exceptions.DuplicateIsbnException;
import giuliaciampa.exceptions.IsbnNotFoundException;
import giuliaciampa.exceptions.YearNotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CatalogoDAO {
    //ATTRIBUTO
    private final EntityManager entityManager;

    //COSTRUTTORE
    public CatalogoDAO(EntityManager em) {
        this.entityManager = em;
    }


    //1. AGGIUNTA DI UN ELEMENTO DEL CATALOGO
    public void save(Catalogo newElement) {

        //controllo codice isbn non esiste già
        TypedQuery<Catalogo> query = this.entityManager.createQuery(
                "SELECT c FROM Catalogo c WHERE c.codiceISBN = :isbn", Catalogo.class);
        query.setParameter("isbn", newElement.getCodiceISBN());

        List<Catalogo> result = query.getResultList();

        if (!result.isEmpty()) {
            throw new DuplicateIsbnException("Impossibile salvare: il codice ISBN '" + newElement.getCodiceISBN() + "' esiste già!");
        }

        //salvataggio
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.persist(newElement);
        transaction.commit();
        System.out.println("l'elemento " + newElement + "è stato aggiunto al catalogo");
    }

    //2. RIMOZIONE DI UN ELEMENTO DAL CATALOGO TRAMITE ISBN
    public void findByIsbnAndRemove(String isbn) {
        TypedQuery<Catalogo> query = this.entityManager.createQuery("SELECT c FROM Catalogo c WHERE c.codiceISBN = :isbn", Catalogo.class);
        query.setParameter("isbn", isbn);

        try {
            Catalogo elementoDaRimuovere = query.getSingleResult();
            //rimozione
            EntityTransaction transaction = this.entityManager.getTransaction();
            transaction.begin();
            this.entityManager.remove(elementoDaRimuovere);
            transaction.commit();
            System.out.println("l'elemento con codice isbn " + isbn + "è stato rimosso");
        } catch (IsbnNotFoundException e) {
            System.out.println("nessun elemento trovato!");
        }

    }

    //3. TROVA PER ISBN

    public Catalogo findByIsbn(String isbn) {
        TypedQuery<Catalogo> query = this.entityManager.createQuery("SELECT c FROM Catalogo c WHERE c.codiceISBN = :isbn", Catalogo.class);
        query.setParameter("isbn", isbn);
        Catalogo elementodalDB = query.getSingleResult();
        System.out.println("l'elemento corrispondente al codice isbn " + isbn + " è stato trovato!");

        return elementodalDB;
    }

    //4. RICERCA PER ANNO PUBBLICAZIONE

    public List<Catalogo> findByYear(int annoPubblicazione) {
        TypedQuery<Catalogo> query = this.entityManager.createQuery("SELECT c FROM Catalogo c WHERE annoPubblicazione = :anno", Catalogo.class);
        query.setParameter("anno", annoPubblicazione);
        List<Catalogo> elementiTrovati = query.getResultList();

        System.out.println("Il libro pubblicato nel " + annoPubblicazione + " è stato trovato!");

        if (elementiTrovati.isEmpty()) {
            throw new YearNotFoundException(annoPubblicazione);
        }
        return elementiTrovati;

    }

    //5. RICERCA PER AUTORE

    public List<Libro> findByAuthor(String autore) {
        TypedQuery<Libro> query = this.entityManager.createQuery("SELECT l FROM Libro l WHERE l.autore = :autore", Libro.class);
        query.setParameter("autore", autore);
        List<Libro> libriTrovati = query.getResultList();
        if (libriTrovati.isEmpty()) {
            System.out.println("Nessun libro trovato in archivio per l'autore: " + autore);
        } else {
            System.out.println("Sono stati trovati " + libriTrovati.size() + " libri di " + autore + "!");
        }
        return libriTrovati;
    }

    //6.RICERCA PER TITOLO O PARTE DI ESSO
    public List<Catalogo> findByTitleOrPartOfIt(String titolo) {
        TypedQuery<Catalogo> query = this.entityManager.createQuery("SELECT c FROM Catalogo c WHERE LOWER(c.titolo)LIKE LOWER(:titolo)", Catalogo.class);
        query.setParameter("titolo", "%" + titolo + "%");

        List<Catalogo> elementiTrovati = query.getResultList();

        if (elementiTrovati.isEmpty()) {
            System.out.println("Nessun elemento trovato nel catalogo contenente: '" + titolo + "'");
        } else {
            System.out.println("Trovati " + elementiTrovati.size() + " elementi corrispondenti!");
        }
        return elementiTrovati;
    }

}





