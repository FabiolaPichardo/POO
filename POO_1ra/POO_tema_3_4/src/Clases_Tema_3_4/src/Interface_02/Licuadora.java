package Interface_02;

public class Licuadora extends Electronico implements MiInterfaz{
    private int velocidades;

    public Licuadora() {
    }

    public Licuadora(int velocidades, double voltaje, String marca, String tipo) {
        super(voltaje, marca, tipo);
        this.velocidades = velocidades;
    }


    public int getVelocidades() {
        return velocidades;
    }

    public void setVelocidades(int velocidades) {
        this.velocidades = velocidades;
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
