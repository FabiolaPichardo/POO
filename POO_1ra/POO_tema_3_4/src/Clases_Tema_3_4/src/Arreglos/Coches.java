package Arreglos;

/**
 * @author kike
 */
public class Coches {
    private String modelo;

    public Coches() {
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Coches(String modelo) {
        this.modelo = modelo;
    }
    
    public String visualizaModelo(){
        return "Modelo= "+this.modelo+" \n";
    }
    
}
