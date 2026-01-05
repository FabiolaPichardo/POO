package E1_SaldoBancarioInsuficiente;

public class CuentaBancaria {
    double saldo;
    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }
    public void retirar(double retiro) throws SaldoInsuficienteException {
        System.out.println("Saldo: $" + saldo);
        System.out.println("Retiro: $" + retiro);

        if (retiro > saldo) {
            throw new SaldoInsuficienteException(">> Su saldo es Insuficiente :(");
        } else {
            saldo -= retiro;
            System.out.println(">> Se hizo el retiro | Saldo actual: $" + saldo);
        }
    }
}




