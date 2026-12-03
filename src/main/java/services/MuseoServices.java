package services;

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
}
