/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Examen;

/**
 *
 * @author glosa
 */
public class Futbolista extends Persona implements Concentrarse{
   private int dorsal;  
   
   public Futbolista(int id, String nombre, int edad, int dorsal) {
        super(id, nombre, edad);
        this.dorsal = dorsal;
    }
   
// Getter y Setter para dorsal 

    /**
     * @return the dorsal
     */
    public int getDorsal() {
        return dorsal;
    }

    /**
     * @param dorsal the dorsal to set
     */
    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }
    
 // Implementar el método concentrarse de la interfaz Concentrarse
    @Override
    public void concentrarse() {
        System.out.println(nombre + " está concentrandose para el partido");
    }

// Método viajar
    public void viajar() {
        System.out.println(nombre + " está viajando para el próximo partido");
    }

// Método entrenar
    public void entrenar() {
        System.out.println(nombre + " está entrenando para el próximo partido");
    }  
   
}
