package examen_23280665;

public class Vector_B extends VectorA {

    public int b=30;

    public Vector_B() {
    }

    public Vector_B(int b) {
        this.b = b;
    }

    public Vector_B(int a, int w) {
        super(w);
        this.b = b;
    }
    
    @Override
    public String view()
    {
        return super.view()+"| Vector B: "+ b;
    }
    
    public void B(){
    }

}
