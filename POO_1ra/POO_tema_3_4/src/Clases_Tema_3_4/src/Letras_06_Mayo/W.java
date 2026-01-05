package Letras_06_Mayo;

public class W {
    public int w;

    public W() {
        //Construsctor predeterminado(sin argumentos)
    }

    public W(int w) {
        //Construvtor con parametros
        this.w = w;
    }
    
    public String view(){
        return "W: "+ this.w;
    }
    
    public void propio_w(){
        System.out.println("Soy el metodo de la clase W");
    }
    
}
