package Ejercicio2_VehiculosConInterfaces;

public class Bicicleta implements Vehiculo{

    @Override
    public void acelerar() {
        System.out.println("La bicicleta esta acelerando");
    }

    @Override
    public void frenar(){
        System.out.println("La bicicleta esta frenando");
    }
}
