package tema_1_2;
import java.util.Scanner;

/**
*Crea una clase Password que se usará para mantener claves con su 
*correspondiente letra. 
*/
public class Password {
    private long clave;
    private char letra;
    /**
     * Constructor predeterminado que inicialice el número de 
     * clave a 0 y la letra a espacio en blanco (será un password 
     * no válido).
     */
    public Password() {
        this.clave=0;
        this.letra=' ';
    }
    /**
     * Constructor que reciba el clave y establezca la 
     * letra que le corresponde.
     */
    public Password(long clave) {
        this.clave = clave;
        this.letra = (char)(this.ajusteLetra());
    }
    
    /**
     * El metodo leer(): solicita el número de la clave y 
     * que ajuste automáticamente la letra 
     */
    public void leer(){
        Scanner leer = new Scanner(System.in);
        System.out.println("Dame el numero: ");
        this.clave = leer.nextLong();
        this.letra = (char)(this.ajusteLetra());        
    }
    /**
     * El metodo mostrarClave: permite mostrar el password a 
     * ocho dígitos, un guion y la letra en mayúscula; por 
     * ejemplo: 00395469-F) **/
    
    public void mostarClave()
    {
       System.out.printf("%08d-%c\n", this.clave, this.letra);
    }
    
    
    /**
     * La función ajusteLetra: Obtiene una letra aleatoria en el 
     * rango de las letras mayusculas, mediante numeros aleatorios, 
     * iniciando en la letra A(ASCII:65) hasta la Z(ASCII:90)
     * @return el numero de aleatrio dentro del rango
    */
    private int ajusteLetra()
    {
        //A = 65  hasta la Z=90
        int ini = 65, fin=90;
        return (int)((fin-ini+1)*Math.random()+ini);
    }
    
    public long getClave() {
        return clave;
    }

    public void setClave(long clave) {
        this.clave = clave;
        this.letra = (char)(this.ajusteLetra());
    }

    public char getLetra() {
        return letra;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    
    
}
