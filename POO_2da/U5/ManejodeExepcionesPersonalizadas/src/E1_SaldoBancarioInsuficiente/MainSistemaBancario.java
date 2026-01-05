package E1_SaldoBancarioInsuficiente;

public class MainSistemaBancario {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("====== SISTEMA BANCARIO =====");
        //CASO INVALIDO
        try {
            CuentaBancaria cuenta1 = new CuentaBancaria(1000);
            cuenta1.retirar(1500);
        }catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        //CASO VALIDO
        try {
            CuentaBancaria cuenta2 = new CuentaBancaria(1000);
            cuenta2.retirar(500);
        }catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}