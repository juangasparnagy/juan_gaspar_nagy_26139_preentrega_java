package com.techlab.articulo.menus;

import java.util.Scanner;

// supongo que no necesito que Menu implemente interfase Identificable

public abstract class Menu {

        protected Scanner scanner; String nombre;

    public Menu(Scanner scanner, String nombre){
        this.scanner = scanner; 
        this.nombre = nombre;
    }
    public String getNombre (){
        return this.nombre;
    }

    //Me parece que lo voy a necesitar para las subclaes.
    public Scanner getScanner (){
        return this.scanner;
    }

    //no estoy seguro si realmente necesito setters para lo demás
    public void setNombre (String nombre){
         this.nombre = nombre;
    }
    public void setScanner (Scanner scanner){
        this.scanner = scanner;
    }
    @Override
    public String toString(){
        return this.getNombre()  + ", el scanner es: " + scanner.toString();
    }
}
