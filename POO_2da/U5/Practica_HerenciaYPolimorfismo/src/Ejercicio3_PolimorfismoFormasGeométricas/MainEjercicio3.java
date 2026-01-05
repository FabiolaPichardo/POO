package Ejercicio3_PolimorfismoFormasGeométricas;

import java.util.ArrayList;
import java.util.List;
public class MainEjercicio3 {
    public static void main(String[] args) {
        List<Forma> formas = new ArrayList<>();
        formas.add(new Rectangulo(5.5, 10.2));
        formas.add(new Circulo(7.5));
        System.out.println();
        System.out.println("--- FORMAS GEOMETRICAS ---");
        for (Forma forma : formas) {
            if (forma instanceof Rectangulo) {
                System.out.println("Rectangulo | " + forma.calcularArea());
            }else if (forma instanceof Circulo) {
                System.out.println("Circulo | " + forma.calcularArea());
            }
        }
    }
}
