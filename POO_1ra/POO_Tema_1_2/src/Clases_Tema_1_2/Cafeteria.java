/*Desarrolla una clase Cafetera con atributos capacidadMaxima (la cantidad 
máxima de café que puede contener la cafetera) y cantidadActual (la cantidad
actual de café que hay en la cafetera). Implementa, los siguientes métodos:

Constructor predeterminado: establece la capacidad máxima y la actual en cero 
(cafetera vacía).

Constructor con la capacidad máxima de la cafetera; inicializa la cantidad 
actual de café igual a la capacidad máxima.

Constructor con la capacidad máxima y la cantidad actual. Si la cantidad actual 
es mayor que la capacidad máxima de la cafetera, la ajustará al máximo.

llenarCafetera(): hace que la cantidad actual sea igual a la capacidad.

servirTaza(int): simula la acción de servir una taza con la capacidad indicada.
Si la cantidad actual de café “no alcanza” para llenar la taza, se sirve lo 
que quede.

vaciarCafetera(): pone la cantidad de café actual en cero.
agregarCafe(int): añade a la cafetera la cantidad de café indicada.*/
package tema_1_2;

/**
 *
 * @author kike
 */
public class Cafeteria {
    private int capacidadMaxima;
    private int capacidadActual;
    
    public Cafeteria(){
    /*Constructor predeterminado: establece la capacidad máxima y }
        la actual en cero (cafetera vacía).*/
     this.setCapMax(1000);
     this.setCapAct(0);
    }
    
    public Cafeteria(int maxima)
    {
    /*Constructor con la capacidad máxima de la cafetera; inicializa la 
        cantidad actual de café igual a la capacidad máxima.*/
        this.setCapAct(maxima);
    }
    
    public Cafeteria(int max, int act)
    {
     /*Constructor con la capacidad máxima y la cantidad actual. Si la 
        cantidad actual es mayor que la capacidad máxima de la cafetera, 
        la ajustará al máximo.*/
        this.setCapAct(act);
        this.setCapMax(max);
        if(this.getCapAct() > max)
        {
            this.setCapMax(max);
        }        
    }
   
    private void setCapMax(int cantidad )
    {
        this.capacidadMaxima = cantidad;
    }
    
    private int getCapMax( )
    {
        return this.capacidadMaxima;
    }    
    
    private void setCapAct(int cantidad )
    {
        this.capacidadActual = cantidad;
    }
    
    private int getCapAct( )
    {
        return this.capacidadActual;
    }     
        
    public void llenarCafetera(){
     /*llenarCafetera(): hace que la cantidad actual sea 
        igual a la capacidad.*/
     if(this.getCapMax() > this.getCapAct())
           this.setCapAct(this.getCapMax());     
     
    System.out.println("La cantidad actual es: "+this.getCapAct());
    }
    
   public int servirTaza(int capacidadIndicada) 
   {
    /*servirTaza(int): simula la acción de servir una taza con la 
       capacidad indicada.Si la cantidad actual de café “no alcanza” 
       para llenar la taza, se sirve lo que quede.*/
       this.capacidadActual -= capacidadIndicada;
       if(this.getCapAct() < 0)
           this.setCapAct(0);
       
       return this.getCapAct();
   }
   public void vaciarCafetera()
   {
   //vaciarCafetera(): pone la cantidad de café actual en cero.
    this.setCapAct(0);
   }
   
   public int agragarCafe(int cantidad)
   {
   //agregarCafe(int): añade a la cafetera la cantidad de café indicada.*/
       if(cantidad >= this.getCapMax())
             this.setCapMax(1000);
      else
           this.capacidadActual += cantidad;
       return this.getCapAct();
   }
}
