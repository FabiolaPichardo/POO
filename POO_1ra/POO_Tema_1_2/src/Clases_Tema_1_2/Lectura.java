package tema_1_2;
import java.io.*; //io = input/output -> entrada/salida
import java.lang.*;

public class Lectura {

    public static void main(String[] args) {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        PrintStream x = System.out;
        
        int i=0, j, y=0, car;
        try{
            char[] cadena;
            cadena = new char[40];
            x.println("Dame un texto: ");
            while(((car = System.in.read()) != ('\r')) && (i < cadena.length))
            {
                cadena[i] = (char)car;
                i++;
            }
            x.println("La cadena es:");
            x.println(cadena);
        }
        catch(IOException e)
        {
            x.println(e);
        }
        
        
    }
    
}
