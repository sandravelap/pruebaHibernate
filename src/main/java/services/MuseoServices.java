package services;

import repositories.MuseoRepository;

public class MuseoServices {

    public String cambiarCiudadPrado(String nuevaCiudad) {
        String respuesta = "";
        MuseoRepository museoRepository = new MuseoRepository();
        if (museoRepository.cambiarCiudadElPrado(nuevaCiudad)){
            respuesta ="Ciudad cambiada correctamente.";
        }else{
            respuesta ="Pues no";
        }
        return respuesta;
    }
}
