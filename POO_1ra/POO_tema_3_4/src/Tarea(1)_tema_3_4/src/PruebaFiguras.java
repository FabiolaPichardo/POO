package Tarea;
/**
 *
 * @author glosa
 */
public class PruebaFiguras {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Objetos de las clases de las figuras 
        Triangulo triangulo = new Triangulo(0, 0, 10, 16);
        Rectangulo rectangulo = new Rectangulo(0, 0, 22, 30);
        Circulo circulo = new Circulo(0, 0, 12);
        
        // Calcular las áreas
        triangulo.calcularArea();
        rectangulo.calcularArea();
        circulo.calcularArea();
        
        // Mostrar las áreas
        System.out.println("==== AREA DE LAS FIGURAS ====");
        System.out.println("Triángulo: " + triangulo.getArea() + " u^2");
        System.out.println("Rectángulo: " + rectangulo.getArea() + " u^2");
        System.out.println("Circulo: " + circulo.getArea() + " u^2");
    }
}
