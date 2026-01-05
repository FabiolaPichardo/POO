package Ejercicio2_VehiculosConInterfaces;

public class Coche implements Vehiculo {
    @Override
    public void acelerar(){
        System.out.println("El coche esta acelerando");
    }
    @Override
    public void frenar(){
        System.out.println("El coche esta frenando");
    }
}
