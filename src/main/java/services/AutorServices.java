package services;


import dtos.AutorDTO;
import entities.Autor;
import repositories.AutorRepository;

import java.sql.Date;
import java.util.ArrayList;

public class AutorServices {

    public ArrayList<AutorDTO> autoresSigloXV (){
        ArrayList<AutorDTO> autores = new ArrayList<>();
        AutorDTO autorAux;
        AutorRepository autorRepository = new AutorRepository();
        for (Autor autorDAO : autorRepository.autorBySiglo(15)){
            autorAux = new AutorDTO();
            autorAux.setNombre(autorDAO.getNombre());
            autorAux.setApellidos(autorDAO.getApellidos());
            autorAux.setFechaNacimiento(Date.valueOf(autorDAO.getFechaNacimiento()));
            autores.add(autorAux);
        }
        return autores;
    }

}
