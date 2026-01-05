/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Examen;

/**
 *
 * @author glosa
 */
public class Entrenador extends Persona implements Concentrarse{
    private String federacion;

    public Entrenador(int id, String nombre, int edad, String federacion) {
        super(id, nombre, edad);
        this.federacion = federacion;
    }
    
// Getter y Setter para federación

    /**
     * @return the federacion
     */
    public String getFederacion() {
        return federacion;
    }

    /**
     * @param federacion the federacion to set
     */
    public void setFederacion(String federacion) {
        this.federacion = federacion;
    }
    
// Implementar el método concentrarse de la interfaz Concentrarse
    @Override
    public void concentrarse() {
        System.out.println(nombre + " está concentrandose para la estrategia del equipo");
    }

    // Método viajar
    public void viajar() {
        System.out.println(nombre + " está viajando con el equipo para el próximo partido");
    }

    // Método dirigir
    public void dirigir() {
        System.out.println(nombre + " está dirigiendo el entrenamiento del equipo");
    }
}
