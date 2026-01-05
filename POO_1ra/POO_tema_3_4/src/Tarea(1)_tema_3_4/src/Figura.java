
package Tarea;

/**
 *
 * @author glosa
 */
public abstract class Figura {
    
    private int coordenada_x;
    private int coordenada_y;
    private int ancho;
    private int alto;
    private double perimetro;
    private double area;

    // Constructor ____________________________________________________________
    public Figura(int coordenada_x, int coordenada_y, int ancho, int alto) {
        this.coordenada_x = coordenada_x;
        this.coordenada_y = coordenada_y;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Getters y Setters _______________________________________________________  
    /**
     * @return the coordenada_x
     */
    public int getCoordenada_x() {
        return coordenada_x;
    }

    /**
     * @param coordenada_x the coordenada_x to set
     */
    public void setCoordenada_x(int coordenada_x) {
        this.coordenada_x = coordenada_x;
    }

    /**
     * @return the coordenada_y
     */
    public int getCoordenada_y() {
        return coordenada_y;
    }

    /**
     * @param coordenada_y the coordenada_y to set
     */
    public void setCoordenada_y(int coordenada_y) {
        this.coordenada_y = coordenada_y;
    }

    /**
     * @return the ancho
     */
    public int getAncho() {
        return ancho;
    }

    /**
     * @param ancho the ancho to set
     */
    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    /**
     * @return the alto
     */
    public int getAlto() {
        return alto;
    }

    /**
     * @param alto the alto to set
     */
    public void setAlto(int alto) {
        this.alto = alto;
    }

    /**
     * @return the perimetro
     */
    public double getPerimetro() {
        return perimetro;
    }

    /**
     * @param perimetro the perimetro to set
     */
    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    /**
     * @return the area
     */
    public double getArea() {
        return area;
    }

    /**
     * @param area the area to set
     */
    public void setArea(double area) {
        this.area = area;
    }
    
    // Método abstracto para calcular el área __________________________________
    public abstract void calcularArea();

}
