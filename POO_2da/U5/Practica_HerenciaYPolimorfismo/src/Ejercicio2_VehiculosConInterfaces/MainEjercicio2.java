package Ejercicio2_VehiculosConInterfaces;

public class MainEjercicio2 {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("--- VEHÍCULOS CON INTERFACES ---");

        Vehiculo bicicleta = new Bicicleta();
        Vehiculo coche = new Coche();

        bicicleta.acelerar();
        bicicleta.frenar();
        coche.acelerar();
        coche.frenar();
    }
}
