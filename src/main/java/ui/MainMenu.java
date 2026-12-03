package ui;

import dtos.AutorDTO;
import dtos.MuseoDTO;
import myLib.UserMethods;
import services.AutorServices;
import services.MuseoServices;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;


public class MainMenu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exitMenu = false;
    AutorServices autorServices = new AutorServices();
    MuseoServices museoServices = new MuseoServices();

    public void showMenu() {
        UserMethods userMethods = new UserMethods();
        do {
            userMethods.myPrinter("Elige una opción: ");
            userMethods.myPrinter("1. Autores del siglo XV. ");
            userMethods.myPrinter("2. Cambiar la ciudad de El Prado. ");
            userMethods.myPrinter("3. Insertar nuevo museo. ");
            userMethods.myPrinter("4. Borrar el museo insertado con el id.");
            userMethods.myPrinter("0. Exit.");
            processOption(requestOption());
        } while (!exitMenu);
    }

    private String requestOption() {
        return this.scanner.nextLine();
    }

    private void processOption(String option) {
        UserMethods userMethods = new UserMethods();

        switch (option) {
            case "0" -> exitMenu = true;
            case "1" -> {
                ArrayList<AutorDTO> autores = autorServices.autoresSigloXV();
                for (AutorDTO autor : autores) {
                    userMethods.myPrinter(autor.getNombre() + " " + autor.getApellidos());
                }
            }
            case "2" -> {
                String nuevaCiudad = userMethods.requestString("Nueva ciudad del museo del Prado");
                String respuesta = museoServices.cambiarCiudadPrado(nuevaCiudad);
                userMethods.myPrinter(respuesta);
            }
            case "3" -> {
                //utilizamos MuseoDTO, que no tiene por qué ser igual que la Entity correspondiente
                //independizo la interfaz con el usuario de la interfaz con la base de datos
                //vamos a pedir solo nombre ciudad y país, que son los no nullables según la BD
                MuseoDTO nuevoMuseo = new MuseoDTO();
                nuevoMuseo.setNombre(userMethods.requestString("Nombre del nuevo museo: "));
                nuevoMuseo.setCiudad(userMethods.requestString("Ciudad: "));
                nuevoMuseo.setPais(userMethods.requestString("País: "));
                userMethods.myPrinter(museoServices.crearMuseo(nuevoMuseo));
            }
            case "4" -> {
                userMethods.myPrinter(museoServices.borrarMuseoById(userMethods.requestInteger("Introduce el id del museo: ")));
            }
            default -> userMethods.myPrinter("Wrong option.");
        }
    }
}