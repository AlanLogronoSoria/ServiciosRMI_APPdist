package org.example;

import java.util.ArrayList;
public class App {
    public static void main(String[] args) {

        ServicioPersona personas = new ServicioPersona();

        Persona persona = new Persona("123312423131", "Edwin", "Sarango");
        personas.insertar(persona);

        personas.insertar(new Persona("098373271", "Will", "Stevans"));
        personas.insertar(new Persona("098373271", "Will", "Stevans"));
        for (Persona x: personas.mostrar()) {
            System.out.println(x);
        }
    }
}

