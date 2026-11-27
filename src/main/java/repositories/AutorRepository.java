package repositories;

import dataBase.EmfSingleton;
import entities.Autor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;

import java.time.LocalDate;
import java.util.List;

public class AutorRepository {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public List<Autor> autorBySiglo(int siglo) {
        List<Autor> autores = null;
        LocalDate fechaFinSiglo = LocalDate.of((siglo*100), 1, 1);
        LocalDate fechaInicioSiglo = LocalDate.of(((siglo-1)*100), 1, 1);

        //aquí comienza nuestro contexto de persistencia asociado a nuestro em
        try(EntityManager em = emf.createEntityManager()){
            Query selectAutor = em.createQuery("from Autor where fechaNacimiento < :finSiglo and fechaNacimiento > :inicioSiglo");
            selectAutor.setParameter("finSiglo", fechaFinSiglo);
            selectAutor.setParameter("inicioSiglo", fechaInicioSiglo);
            autores = selectAutor.getResultList();
        }catch (Exception e){
            System.out.println(e);
        }
        return autores;
    }
}
