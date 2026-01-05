package Ejercicio5_PolimorfismoSistemaPagos;

public class PagoConTargeta extends Pago{
    @Override
    public void procesarPago() {
        System.out.println("Procesando pago con targeta");
    }
}
