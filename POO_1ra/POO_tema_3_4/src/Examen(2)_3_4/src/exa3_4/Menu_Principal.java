/*En la clase que contiene el método se tiene que crear un Menú principal que me 
permita seleccionar si se desea trabajar con 1.aves 2.perros 3.salir del sistema.
Crear un objeto de la clase ave y otro objeto de la clase perro llenando todos 
sus datos capturados desde el teclado. 
En ambos objetos se tienen que mandar llamar a sus correspondientes 5 métodos, 
capturando desde el teclado sus correspondientes parámetros*/

package exa3_4;
import java.util.Scanner;

public class Menu_Principal {

    public static void main(String[] args) {
        
       Scanner leer = new Scanner(System.in);
       int opcion;
                 
       Ave objave = new Ave(20, 4, 5, "Rigoberto", 0.2, 0.5);  
       Perro objperro = new Perro("Lili", "Doky", 0.5, 9);
           
       do{
           System.out.println("=================== MENU PRINCIPAL ===================");
           System.out.println("Elige una opcion. Con que animal quieres trabajar?:");
           System.out.println("1. Con Aves *pio pio*");
           System.out.println("2. Con Perros *guau guau*");
           System.out.println("3. Nah, salir");
           System.out.println();
           System.out.println("ELIJO: "); 
        
        opcion = leer.nextInt();
        
        switch(opcion){
            
             case 1:   //AVE               
                System.out.println("__________________________________________________________");
                System.out.println();
                System.out.println("AVE");
                System.out.println("Descripción: " + objave.getDescripcion());
                System.out.println(objave.getNombre()+" ha recorrido " + objave.getDistancia()+
                        " km y volo durante " + objave.getTiempo()+ " horas");
                System.out.println("Asi que su velocidad en vuelo es de " + 
                        objave.getVelocidad_en_vuelo() + " km/h");
                System.out.println("Ademas tiene un peso de " + objave.getPeso()+ 
                        " y mide "+objave.getAltura()+" metros"); 
                System.out.println();
                System.out.println();
                break;
                
             case 2: //PERRO
                 System.out.println("__________________________________________________________");
                 System.out.println();
                 System.out.println("PERRO");
                 System.out.println("El perro se llama "+objperro.getNombre()+
                         "su dueño se llama "+ objperro.getDueno());               
                 System.out.println(objperro.getNombre()+" pesa "+objperro.getPeso()+" kg "
                         + "y mide "+objperro.getAltura()+ " metros");
                System.out.println();       
                System.out.println();
                break;
                 
             case 3: //SALIR
                System.out.println("ok, bye bye...");
                 break;
             default:
                    System.out.println("Error. Seleccione una opcion valida");     
         }
        } while (opcion != 3);

        leer.close();
    }

 
}
        

