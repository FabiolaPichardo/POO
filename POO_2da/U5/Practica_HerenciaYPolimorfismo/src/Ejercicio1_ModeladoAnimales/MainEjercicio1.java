package Ejercicio1_ModeladoAnimales;

public class MainEjercicio1 {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("---- MODELADO DE ANIMALES ----");
        Animal[] animales = new Animal[3];
        animales[0] = new Perro();
        animales[1] = new Gato();
        animales[2] = new Vaca();
        for (Animal animal : animales) {
           animal.hacerSonido();
        }
    }
}

