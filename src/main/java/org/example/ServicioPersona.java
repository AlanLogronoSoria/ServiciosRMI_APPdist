package org.example;

import java.util.ArrayList;
import java.util.Iterator;

public class ServicioPersona {
    private ArrayList<Persona> personas;
    private Persona persona;

    public ServicioPersona(){
        personas = new ArrayList<Persona>();
    }

    public void insertar(Persona persona){personas.add(persona);}
    public ArrayList<Persona> mostrar() {return personas;}

    public Persona getPersona(String cedula) {
        for (Persona persona : personas) {
            if (persona.getCedula().equals(cedula)) {this.persona = persona;}
        }
        return persona;
    }

    public void eliminar(String cedula){
        for (Iterator<Persona> iterator = personas.iterator();
             iterator.hasNext();) {
            Persona persona = iterator.next();
            if (persona.getCedula().equals(cedula)) {iterator.remove();}
        }
    }
}


