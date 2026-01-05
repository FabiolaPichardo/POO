package examen_23280665;

import examen_23280665.Vector2;
import examen_23280665.Vector1;

public class Vectores_din<V> {

    V[] posicion;
    int e;

    public Vectores_din() {
        this.posicion = null;
    }

    public Vectores_din(V[] posicion) {
        this.posicion = posicion;
    }

    public Vectores_din(int e, V... posicion) {
        this.posicion = posicion;
        this.e = e;
    }

    public Vectores_din(int e, int opc) {
        if (opc == 1) {
            this.posicion = (V[]) new Vector1[e];
            insertarVector1();
        } else {
            this.posicion = (V[]) new Vector2[e];
            insertarVector2();
        }
    }

    public void insertarVector1() {
        int i = 0;
        while (i < this.posicion.length) {
            this.posicion[i] = (V) new Vector1();
            i++;
        }
    }

    public void insertarVector2() {
        int i = 0;
        do {
            this.posicion[i] = (V) new Vector2();
            i++;
        } while (i < this.posicion.length);
                System.out.println("----------------------");
    }

    public void verInfo() {
        int i;
        System.out.println("e: "+this.e);
        System.out.println(" ");
        for(i=0; i < this.posicion.length; i++)
        {
           if(this.posicion[i] instanceof Vector1)
                System.out.println("Posicion["+i+"] : "+
                        ((Vector1)this.posicion[i]).verVector1());
           else{
               if(this.posicion[i] instanceof Vector2)
                    System.out.println("posicion["+i+"] : "+
                        ((Vector2)this.posicion[i]).verVector2());
               }
        }
    }

}
