/*Crear una clase llamada "Ave" esta clase NO es abstracta pero hereda de la 
clase Animal todos sus atributos y sus métodos, pero también implementa la 
interfaz de Acciones_básicas. 
Esta clase además cuenta con los atributos velocidad_de_vuelo y descripción, 
en esta clase vamos a darle funcionalidad a los métodos heredados que ustedes 
propusieron en el inciso a. También se tiene que contar con un método que 
calcule el tiempo que necesita un ave en particular si vuela a 5 km utilizando 
el atributo velocidad_en_vuelo. 
Los métodos de la interfase también le tienen que dar funcionalidad. V = d/t*/

package exa3_4;

import exa3_4.Acciones_Basicas;

public class Ave extends Animal implements Acciones_Basicas{
    
    private double distancia;
    private double tiempo;
    private double velocidad_en_vuelo;
    private String descripcion = "Esta ave es un perico verde que habla, lo llamo Rigoberto";

    
    //Constructor
    
    public Ave(double distancia, double tiempo, double velocidad_en_vuelo, 
            String nombre, double altura, double peso) {
        super(nombre, altura, peso);
        this.distancia = distancia;
        this.tiempo = tiempo;
        this.velocidad_en_vuelo = velocidad_en_vuelo;
    }


   
    //Setters y Getters
    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getTiempo() {
        return tiempo;
    }

    public void setTiempo(double tiempo) {
        this.tiempo = tiempo;
    }

    public double getVelocidad_en_vuelo() {
        return velocidad_en_vuelo;
    }

    public void setVelocidad_en_vuelo(double velocidad_en_vuelo) {
        this.velocidad_en_vuelo = velocidad_en_vuelo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    
    //Metodos heredados de Animal
    @Override
    public String TipoAnimal(){
        return "Este animal es un ave";
    }
    
    @Override
    public double peso(){
        System.out.println("El ave pesa estos kilos:");
        return 0.4;
    }
    
    //Metodos heredados de La Interface
    @Override
    public String acariciar(String acariciar){
        return "El ave se deja "+acariciar;
    }
    
    @Override
    public String llamar(String llamando){
        return "Estoy "+llamando+" al ave";
    }

    //Metodo para calcular velocidad
    public double calcularvelocidad(){
        this.velocidad_en_vuelo = this.distancia/this.tiempo;
        return this.velocidad_en_vuelo;        
    }
   
    //Metodo que describe al ave
    public String Descripcion(){
        return this.descripcion;
    }
}


