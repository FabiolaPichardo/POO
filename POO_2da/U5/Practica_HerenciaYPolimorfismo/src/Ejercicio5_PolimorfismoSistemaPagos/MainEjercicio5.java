package Ejercicio5_PolimorfismoSistemaPagos;

public class MainEjercicio5 {
    public static void main(String[] args) {
        Pago[] pagos = new Pago[3];
        pagos[0] = new PagoConTargeta();
        pagos[1] = new PagoEnEfectivo();
        pagos[2] = new PagoConCheque();
        System.out.println();
        System.out.println("--- SISTEMA DE PAGOS ---");
        for (Pago pago : pagos) {
            pago.procesarPago();
        }
    }
}
