package Ejercicio5_PolimorfismoSistemaPagos;

public class PagoConCheque extends Pago {
    @Override
    public void procesarPago() {
        System.out.println("Procesando pago con cheque");
    }
}
