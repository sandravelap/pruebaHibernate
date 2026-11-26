package ui;

import database.StructureDB;
import myLib.UserMethods;
import java.util.Scanner;


public class MainMenu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exitMenu = false;


    public void showMenu(){
        UserMethods userMethods = new UserMethods();
        do{
            userMethods.myPrinter("Elige una opción: ");
            userMethods.myPrinter("1. Crear base de datos");
            userMethods.myPrinter("2. Carga las nuevas obras del xml");
            userMethods.myPrinter("3. Genera un json con las obras de un museo.");
            userMethods.myPrinter("4. Autores del siglo XVI. ");
            userMethods.myPrinter("0. Exit.");
            processOption(requestOption());
        }while(!exitMenu);
    }
    private String requestOption(){
        return this.scanner.nextLine();
    }

    private void processOption(String option){
        UserMethods userMethods = new UserMethods();

        switch(option){
            case "0" -> exitMenu = true;
            case "1" -> {
                StructureDB structureDB = new StructureDB();
                userMethods.myPrinter(structureDB.loadScript());
            }
            case "2" -> {

            }
            case "3" -> {

            }

            default -> userMethods.myPrinter("Wrong option.");
        }
    }
}
