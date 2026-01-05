/* a) crear una clase llamada animal esta clase abstracta debe tener tres 
atributos de tipo private ustedes definen cada tributo también esta clase tiene 
que contener dos métodos abstractos que ustedes tienen que proponer solo que 
reciben mínimo un parámetro y regresen un tipo de dato diferente a void*/

package exa3_4;

public abstract class Animal {
    
    //3 Atributos
    private String nombre;
    private double altura;
    private double peso;

    
    //Constructores  
    public Animal(String nombre, double altura, double peso) {
        this.nombre = nombre;
        this.altura = altura;
        this.peso = peso;
    }    
  
    //Setters y Getters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
           
    //2 Metodos abstractos    
    public abstract String TipoAnimal();
    public abstract double peso();         
   
//______________________________________________________________________________   
      
    
   /* public interface Acciones_Basicas {
    
    public String llamar();
    public String moverse();
    
}*/
    
    
}   
