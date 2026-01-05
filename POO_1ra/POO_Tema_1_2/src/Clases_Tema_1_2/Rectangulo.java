/*
Crear una clase Rectángulo que modele rectángulos por medio de cuatro 
puntos (los vértices).
Dispondrá de dos constructores: 
1. Que cree un rectángulo partiendo de sus cuatro vértices
2. Que cree un rectángulo partiendo de la base y la altura, 
    de forma que su vértice inferior izquierdo esté en (0,0). 

La clase también incluirá un método para calcular la superficie.
 */
package Clases_Tema_1_2;

public class Rectangulo {

    private double x1, y1, x2, y2, x3, y3, x4, y4;

    //                   coodOrigen                    CoodFinal
    public Rectangulo(double origx1, double origy1, double fx4, double fy4) {   //si origx1=0, origy1=0 | fx4 = 15, fy4=30
        this.setX1(origx1);
        this.setY1(origy1);
        this.setX2(origx1);
        this.setY2(fy4);        
        this.setX3(fx4);
        this.setY3(origy1); 
        this.setX4(fx4);
        this.setY4(fy4);        
    }

    public Rectangulo(double altura, double base) {  // base = 25 y altura = 16
        this.setX1(0);
        this.setY1(0);
        this.setX2(0);
        this.setY2(altura);        
        this.setX3(base);
        this.setY3(0); 
        this.setX4(base);
        this.setY4(altura);        
    }

    private void setX1(double x) {
        this.x1 = x;
    }

    private double getX1() {
        return this.x1;
    }

    private void setX2(double x) {
        this.x2 = x;
    }

    private double getX2() {
        return this.x2;
    }

    private void setX3(double x) {
        this.x3 = x;
    }

    private double getX3() {
        return this.x3;
    }

    private void setX4(double x) {
        this.x4 = x;
    }

    private double getX4() {
        return this.x4;
    }
    
    private void setY1(double y) {
        this.y1 = y;
    }

    private double getY1() {
        return this.y1;
    }

    private void setY2(double y) {
        this.y2 = y;
    }

    private double getY2() {
        return this.y2;
    }

    private void setY3(double y) {
        this.y3 = y;
    }

    private double getY3() {
        return this.y3;
    }

    private void setY4(double y) {
        this.y4 = y;
    }

    private double getY4() {
        return this.y4;
    }

    public double superficie() {
        //      x4= base, y4=altura
        return this.getX4() * this.getY4();
    }

}
