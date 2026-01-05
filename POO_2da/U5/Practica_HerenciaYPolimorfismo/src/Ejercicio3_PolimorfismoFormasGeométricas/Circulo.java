package Ejercicio3_PolimorfismoFormasGeométricas;
public class Circulo extends Forma{
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }
    @Override
    String calcularArea() {
        return "Area: "+ (3.1416 * radio * radio);
    }
}
