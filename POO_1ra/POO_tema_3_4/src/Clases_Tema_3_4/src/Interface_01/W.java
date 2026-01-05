
package Interface_01;

/**
 *
 * @author glosa
 */
public abstract class W {
    public int w;

    public W() {
        //PREDETERMINADO, SIN ARGUMENTOS O PARAMETROS
    }

    public W(int w){
        //CONSTRUCTOR, CON ARGUMENTOS O PARAMETROS
        this.w = w;
    }
    
    public String view(){
        return "W: "+ this.w;
    }
    
    public void propio_w()
    {
        System.out.println("Soy el metodo de la Clase W");
    }
    
    public abstract void beber();
}

