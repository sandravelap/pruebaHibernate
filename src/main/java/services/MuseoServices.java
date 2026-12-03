package services;

import dtos.MuseoDTO;
import entities.Museo;
import jakarta.persistence.RollbackException;
import repositories.MuseoRepository;

public class MuseoServices {

    public String cambiarCiudadPrado(String nuevaCiudad) {
        String respuesta = "";
        MuseoRepository museoRepository = new MuseoRepository();
        try {
            if (museoRepository.cambiarCiudadElPrado(nuevaCiudad)){
                respuesta ="Ciudad cambiada correctamente.";
            }else{
                respuesta ="Pues no";
            }
        }catch (RollbackException re){
            respuesta = "Algo cambió en la base de datos y se ha hecho un rollback";
        }
        catch (Exception e) {
            respuesta = "no se ha podido hacer la actualización " + e.getMessage();
        }
        return respuesta;
    }

    public String crearMuseo(MuseoDTO nuevoMuseo) {
        MuseoRepository museoRepository = new MuseoRepository();
        String respuesta ="";
        //transformamos el museodto en entity:
        Museo museoEntity = new Museo();
        museoEntity.setNombre(nuevoMuseo.getNombre());
        museoEntity.setCiudad(nuevoMuseo.getCiudad());
        museoEntity.setPais(nuevoMuseo.getPais());
        //se lo paso al repositorio para que lo persista
        try {
            museoRepository.insertMuseo(museoEntity);
            respuesta = "Museo insertado";
        } catch (RollbackException re){
            respuesta = "Rollback";
        }
        catch (Exception e) {
            respuesta = "Algo ha ido mal: " +e.getMessage();
        }
        return respuesta;
    }

    public String borrarMuseoById(Integer idMuseo) {
        MuseoRepository museoRepository = new MuseoRepository();
        String respuesta="";
        try {
            if(museoRepository.borrarMuseobyId(idMuseo)){
                respuesta="Museo borrado";
            }else{
                respuesta ="El museo indicado no existe";
            }
        } catch (Exception e) {
            respuesta = "Algo ha pasado: " + e.getMessage();
        }
        return respuesta;
    }
}
