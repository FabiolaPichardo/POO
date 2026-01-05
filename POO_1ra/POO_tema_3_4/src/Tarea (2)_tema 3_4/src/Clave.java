/**
 *
 * @author glosa
 */
public class Clave {
    
    // Atributos
    private long numero;
    private char letra;

    
    // 1. Constructor predeterminado
    public Clave(long numero, char letra) {
        this.numero = numero;
        this.letra = letra;
    }
    
    
    // 2. Constructor que recibe un número
    public Clave() {
        this.numero = 12345678;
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

    // Método para calcular la letra 
    private char calcularLetra(long numero) {
        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        return letras.charAt((int) (numero % 26));
    }

    
    // 4. Método leer() 
    public void leer(long numero) {
        this.numero = numero;
        this.letra = calcularLetra(numero);
    }

    
    // 5. Método para mostrar la clave 
    public String mostrar() {
        return String.format("%08d-%c", this.numero, this.letra);
    }

    
    // Método main
    public static void main(String[] args) {
        Clave clave = new Clave();
        System.out.println("La clave es: " + clave.mostrar());

    }
}
