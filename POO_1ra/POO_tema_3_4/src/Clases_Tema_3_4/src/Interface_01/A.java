package Interface_01;

/**
 *
 * @author glosa
 */    
public class A extends W {

    public int a;

    public A() {
        //CONSTRUCTOR PREDETERMINADO DE LA CLASE A
    }

    public A(int a) {
        //CONSTRUCTOR PROPIO DE LA CLASE A
        this.a = a;
    }

    public A(int a, int w) {
        super(w);
        this.a = a;
    }
    
    @Override
    public String view()
    {
        return super.view()+"| A: "+ a;
    }
    
    public void propio_a(){
        System.out.println("Soy el metodo de la Clase A");
    }

    @Override
    public void beber() {
        System.out.println("Me agrada la Fanta!!!");
    }

}
