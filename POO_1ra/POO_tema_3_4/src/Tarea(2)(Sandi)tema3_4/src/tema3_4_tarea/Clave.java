
package tema3_4_tarea;

//Sandy GR ..23280670
import java.util.Scanner;

public class Clave {

    
    private long numero;
    private char letra;


    public Clave() {
        this.numero = 0;
        this.letra = ' ';
    }

    public Clave(long numero) {
        this.numero = numero;
        this.letra = calcularLetra(numero);
    }

    
    public long getNumero() {
        return numero;
    }

    public void setNumero(long numero) {
        this.numero = numero;
        this.letra = calcularLetra(numero);
    }

    public char getLetra() {
        return letra;
    }

    
    public void leer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduzca el numero: ");
        this.numero = scanner.nextLong();
        this.letra = calcularLetra(numero);
    }


    public String mostrarClave() {
        String formato = "%08d-%c";
        return String.format(formato, numero, letra);
    }

   
    private char calcularLetra(long numero) {
        int residuo = (int) (numero % 26);
        char letra = (char) ('A' + residuo);
        return letra;
    }
}


  