package giuliaciampa.DAO;

import giuliaciampa.entities.Utente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

public class UtenteDAO {

    //ATTRIBUTO
    private final EntityManager entityManager;

    //COSTRUTTORE
    public UtenteDAO(EntityManager em) {
        this.entityManager = em;
    }

    //METODO SAVE
    public void save(Utente nuovoUtente) {

        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.persist(nuovoUtente);
        transaction.commit();
        System.out.println(nuovoUtente + "aggiunto!");
    }

    //TROVA TRAMITE TESSERA
    public Utente findByTessera(String numeroTessera) {
        TypedQuery<Utente> query = this.entityManager.createQuery(
                "SELECT u FROM Utente u WHERE u.numeroTessera = :tessera", Utente.class
        );
        query.setParameter("tessera", numeroTessera);
        try {
            return query.getSingleResult();
        } catch (jakarta.persistence.NoResultException e) {
            return null;
        }
    }
}




