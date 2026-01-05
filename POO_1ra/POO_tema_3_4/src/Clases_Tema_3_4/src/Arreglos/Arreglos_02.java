package Arreglos;

import Arreglos.Celulares;
import Arreglos.Coches;

/**
 * @author kike
 */
public class Arreglos_02<T> {

    T[] g;
    int f;

    public Arreglos_02() {
        this.g = null;
    }

    public Arreglos_02(T[] g) {
        this.g = g;
    }

    public Arreglos_02(int f, T... g) {
        this.g = g;
        this.f = f;
    }

    public Arreglos_02(int f, int opc) {
        if (opc == 1) {
            this.g = (T[]) new Coches[f];
            insertarCoches();
        } else {
            this.g = (T[]) new Celulares[f];
            insertarCelulares();
        }
    }

    public void insertarCoches() {
        int i = 0;
        while (i < this.g.length) {
            this.g[i] = (T) new Coches();
            i++;
        }
    }

    public void insertarCelulares() {
        int i = 0;
        do {
            this.g[i] = (T) new Celulares();
            i++;
        } while (i < this.g.length);
    }

    public void mostrarInfo() {
        int i;
        System.out.println("f: "+this.f);
        System.out.println("-----------------\n");
        for(i=0; i < this.g.length; i++)
        {
           if(this.g[i] instanceof Coches)
                System.out.println("g["+i+"]= "+
                        ((Coches)this.g[i]).visualizaModelo());
           else{
               if(this.g[i] instanceof Celulares)
                    System.out.println("g["+i+"]= "+
                        ((Celulares)this.g[i]).visualizaNombre());
               }
        }
    }

}
