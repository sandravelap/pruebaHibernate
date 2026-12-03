package repositories;

import dataBase.EmfSingleton;
import entities.Museo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.RollbackException;

public class MuseoRepository {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();

    public boolean cambiarCiudadElPrado(String nuevaCiudad) throws RollbackException, Exception {
        boolean cambio = false;
        EntityManager em = emf.createEntityManager();
        //necesito comenzar la transacción antes de recuperar las entidades que voy a modificar
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Museo museoPrado = (Museo) em.createQuery("from Museo where nombre like 'Museo Nacional del Prado'").getSingleResult();
        museoPrado.setCiudad(nuevaCiudad);
        em.persist(museoPrado);
        tx.commit();
        em.close();
        cambio = true;
        return cambio;
    }

    public void insertMuseo(Museo museoEntity) throws RollbackException, Exception{
        EntityManager em = emf.createEntityManager();
        //para insertar necesito transaction
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(museoEntity);
        tx.commit();
        em.close();
    }

    public boolean borrarMuseobyId(Integer idMuseo) throws Exception{
        boolean borrarOK= false;
        EntityManager em = emf.createEntityManager();
        Museo museoEntity = em.find(Museo.class, idMuseo);
        if (museoEntity !=null){
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.remove(museoEntity);
            tx.commit();
            borrarOK= true;
        }
        em.close();
        return borrarOK;
    }
}
