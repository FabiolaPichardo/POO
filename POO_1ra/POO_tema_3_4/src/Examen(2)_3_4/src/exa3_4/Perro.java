/*Crear una clase llamada "Perro". Esta clase NO es abstracta pero hereda de la 
clase Animal todos sus atributos y sus métodos,  pero también implementa la 
interface Acciones_básicas. Esta clase además cuenta con el atributo dueño, en 
esta clase vamos a darle funcionalidad a los métodos heredados que ustedes 
propusieron en el inciso a,  pero es necesario que la funcionalidad sea 
totalmente diferente a la definida en la clase Ave. Los métodos de la interface 
también le tienen que dar funcionalidad, pero es necesario que la funcionalidad 
sea totalmente diferente que la definida en la clase Avepackage exa3_4;*/

package exa3_4;

import exa3_4.Acciones_Basicas;

public class Perro extends Animal implements Acciones_Basicas {

    
   public String dueno;

   //Constructor
    public Perro(String dueno, String nombre, double altura, double peso) {
        super(nombre, altura, peso);
        this.dueno = dueno;
    }


    public String getDueno() {
        return dueno;
    }

    public void setDueño(String dueno) {
        this.dueno = dueno;
    }

    
    //Metodos heredados de Animal
    @Override
    public String TipoAnimal(){
        return "Este es mi perro";
    }
    
    @Override
    public double peso(){
        System.out.println("Mi perro pesa, en kilos :");
        return 9.5;
    }
    
    //Metodos heredados de La Interface
    @Override
    public String acariciar(String acariciar){
        return acariciar+" a mi perro es agradable";
    }
    
    @Override
    public String llamar(String llamando){
        return "¿Estas "+llamando+" a mi perro? Ja, no te hara caso";
    }
      
}
