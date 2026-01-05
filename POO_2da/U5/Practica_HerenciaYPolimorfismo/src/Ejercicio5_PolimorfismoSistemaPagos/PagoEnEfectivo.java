package Ejercicio5_PolimorfismoSistemaPagos;

public class PagoEnEfectivo extends Pago {
    @Override
    public void procesarPago() {
        System.out.println("Procesando pago en efectivo");
    }
}
