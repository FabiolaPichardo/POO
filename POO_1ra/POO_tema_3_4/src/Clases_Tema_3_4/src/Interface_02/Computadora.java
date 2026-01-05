package Interface_02;

public class Computadora extends Electronico implements MiInterfaz {
    private String modelo;

    public Computadora(double voltaje, String marca, String tipo) {
        super(voltaje, marca, tipo);
    }

    public Computadora(String modelo, double voltaje, String marca, String tipo) {
        super(voltaje, marca, tipo);
        this.modelo = modelo;
    }

    /**
     * @return the modelo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * @param modelo the modelo to set
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void procesoEncender() {
        System.out.println("Precionar encendido!!");
    }

    @Override
    public double calcularCantidad(double precio) {
        return precio*10;
    }

    @Override
    public void encender() {
        System.out.println("Encendido!!");
    }

    @Override
    public void mostrar() {
        System.out.println("Esta encendida la computadora!!");
    }
    
    
    
}
