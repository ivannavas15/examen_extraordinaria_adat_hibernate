package services;

import entities.Libro;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class LibroService {
    public void insertAll(List<Libro> libros, Session session) {
        Transaction tx = session.beginTransaction();
        try{
            for (Libro l :libros){
                session.persist(l);
            }
            tx.commit();
        }catch (Exception e){
            if(tx != null) tx.rollback();
            throw e;
        }
    }

    public List<Libro> findByGenero(String genero, Session session){
        return session.createQuery("from Libro l where l.genero = :genero", Libro.class).setParameter("genero", genero).getResultList();
    }

    public List<Libro> findByYearRange(Integer yearFrom, Integer yearTo, Session session){
        return session.createQuery("from Libro l where l.anioPublicacion between :yearFrom and :yearTo", Libro.class).setParameter("yearFrom", yearFrom).setParameter("yearTo", yearTo).getResultList();
    }

    public List<Libro> findAvailable(Session session){
        return session.createQuery("from Libro l where l.disponible = true", Libro.class).getResultList();
    }
}
