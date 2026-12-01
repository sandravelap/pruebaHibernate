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
        // el repositorio me devuelve una lista de entities de Autor List<Autor>
        //mapeo cada Autor de la entidad (base de datos) a un AutorDTO para el Front End
        for (Autor autorEntity : autorRepository.autorBySiglo(15)){
            autorAux = new AutorDTO();
            autorAux.setNombre(autorEntity.getNombre());
            autorAux.setApellidos(autorEntity.getApellidos());
            autorAux.setFechaNacimiento(Date.valueOf(autorEntity.getFechaNacimiento()));
            autores.add(autorAux);
        }
        return autores;
    }

}
