/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Examen;

/**
 *
 * @author glosa
 */
public class PruebaEquipo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Crear objetos de Futbolista y Entrenador
        Futbolista futbolista = new Futbolista(1, "Fernando", 25, 10);
        Entrenador entrenador = new Entrenador(2, "Carlos", 45, "Federación Nacional");

        // Probar métodos
        System.out.println("================== HERENCIA Y POLIMORFISMO ===================");
        System.out.println();
        
        System.out.println("Prueba Futbolista:");
        futbolista.concentrarse();
        futbolista.viajar();
        futbolista.entrenar();

        System.out.println("\nPrueba Entrenador:");
        entrenador.concentrarse();
        entrenador.viajar();
        entrenador.dirigir();
    }
    
}
