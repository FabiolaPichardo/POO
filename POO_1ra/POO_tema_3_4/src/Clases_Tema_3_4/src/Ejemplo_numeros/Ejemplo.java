package ejemplo;

public class Ejemplo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int a,b,c, suma;
       suma = c = 0;
       a=2;
       System.out.println("1 al cubo es: 1");
       b=2;
       while( b <= 5 )
       {
           do{
               if(a % 2 != 0)
               {
                   suma += a;
                   c++;
               }
               a++;
           }while(c < b);
           if(b == c)
           {
               System.out.println(b+" al cubo es: "+suma);
               suma = c = 0;
           }
       b++;
       }
       
    }
    
}
