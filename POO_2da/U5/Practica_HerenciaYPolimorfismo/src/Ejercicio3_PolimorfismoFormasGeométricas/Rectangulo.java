package Ejercicio3_PolimorfismoFormasGeométricas;

public class Rectangulo extends Forma{

    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    String calcularArea() {
        return "Area: "+ (base*altura);
    }
}
