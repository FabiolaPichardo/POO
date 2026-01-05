package tarea;
/**
 *
 * @author glosa
 */
public class Clave {
    
   // Atributos
    private long numero;
    private char letra;

    // 1. Constructor predeterminado
    public Clave() {
        this.numero = 0;
        this.letra = ' ';
    }

    // 2. Constructor que recibe un número
    public Clave(long numero) {
        this.numero = numero;
        this.letra = calcularLetra(numero);
    }

    // 3. Getters y Setters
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

    // Método privado para calcular la letra correspondiente
    private char calcularLetra(long numero) {
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        return letras.charAt((int) (numero % 23));
    }

    // 4. Método leer() que acepta un número como argumento y ajusta automáticamente la letra
    public void leer(long numero) {
        this.numero = numero;
        this.letra = calcularLetra(numero);
    }

    // 5. Método para mostrar la clave a ocho dígitos, un guion y la letra en mayúscula
    public String mostrar() {
        return String.format("%08d-%c", this.numero, this.letra);
    }


    public static void main(String[] args) {
        Clave clave2 = new Clave(16122707);
        System.out.println("La clave es: " + clave2.mostrar());
    }
}

