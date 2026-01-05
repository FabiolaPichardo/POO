package Tarea_tema_1_2;

/**
 *
 * @author glosa
 */
public class Factura {
    
    //VARIABLES DE INSTANCIA-Atributos
    private String numeroPieza;
    private String descripcionPieza;
    private int totalPiezas;
    private double precio;
    
    
    //CONSTRUCTOR CON PARÁMETROS
    public Factura(String numeroPieza, String descripcionPieza, int totalPiezas, double precio) {
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        this.totalPiezas = totalPiezas;
        this.precio = precio;
    }
    
    
    //MÉTODOS SET Y GET

    /**
     * @return the numeroPieza
     */
    public String getNumeroPieza() {
        return numeroPieza;
    }

    /**
     * @param numeroPieza the numeroPieza to set
     */
    public void setNumeroPieza(String numeroPieza) {
        this.numeroPieza = numeroPieza;
    }

    /**
     * @return the descripcionPieza
     */
    public String getDescripcionPieza() {
        return descripcionPieza;
    }

    /**
     * @param descripcionPieza the descripcionPieza to set
     */
    public void setDescripcionPieza(String descripcionPieza) {
        this.descripcionPieza = descripcionPieza;
    }

    /**
     * @return the totalPiezas
     */
    public int getTotalPiezas() {
        return totalPiezas;
    }

    /**
     * @param totalPiezas the totalPiezas to set
     */
    public void setTotalPiezas(int totalPiezas) {
        this.totalPiezas = totalPiezas;
    }

    /**
     * @return the precio
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * @param precio the precio to set
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    
    //MÉTODO QUE DEVUELVE UN VALOR DOUBLE
    
    //metodo con parametros
    public double obtenerMontoFactura(int numPiezas, double precioPieza){
        //If numPiezas es negativo = 0
        //If precio es negativo = 0
        if (numPiezas < 0){
        numPiezas=0;
    }
        if(precioPieza < 0){
        precioPieza = 0;
    }
        double resultado = numPiezas*precioPieza;
        return resultado;
    }
    
    //metodo sin parametros
    public double obtenerMontoFacturaSinParametros(){
        if (totalPiezas < 0){
        totalPiezas=0;
    }
        if(precio < 0){
        precio= 0;
    }
        double resultado = totalPiezas*precio;
        return resultado;
    }
}
