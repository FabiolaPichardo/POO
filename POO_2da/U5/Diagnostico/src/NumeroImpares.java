public class NumeroImpares {
    int[] numero;

    public NumeroImpares(int[] numero) {
        this.numero = numero;
    }
    public void contarImpares() {
        int suma = 0;

        for (int numero: numero) {
            if(numero % 2 != 0) {
                suma += numero;
            }
        }

        /*for (int i = 0; i < numero.length; i++) {
            if (numero[i] % 2 != 0) { //si al dividir el numero entre 2 el residuo NO es 0 entonces sumar
                suma += numero[i];
            }
        }*/

        System.out.println("La suma de los impares es: " + suma);

        /*Si de casualidad los numeros fueran doubles, para que solo muestre unos pocos decimales se hace un 'cast'
        * "%.numdeDecimalesf"*/
    }
}
