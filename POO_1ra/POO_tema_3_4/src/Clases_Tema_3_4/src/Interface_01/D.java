package Interface_01;

/**
 *
 * @author glosa
 */
public class D extends A{
    public int d;

    public D() {
        //CONSTRUCTOR PREDETERMINADO DE LA CLASE D
    }

    public D(int d) {
        //CONSTRUCTOR CON ARGUMENTO DE LA CLASE D
        this.d = d;
    }

    public D(int d, int a, int w) {
        super(a, w);
        this.d = d;
    }
    
    @Override
    public String view(){
      return "D : "+ d +" | " +super.view();
    }
    
    public String viewAll(){
        return "| W: "+ w +"| A: "+ a +"| D: "+ d;
    }
    
    public void propio_d(){
        System.out.println("Soy el metodo de la Clase D");
    }
    
    @Override
    public void beber(){
        System.out.println("A mi me gusta la Manzanita !!");
    }
    
}


