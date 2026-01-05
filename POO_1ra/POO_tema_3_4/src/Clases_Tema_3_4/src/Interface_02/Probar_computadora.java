package Interface_02;

public class Probar_computadora {

    public static void main(String[] args) {
        Computadora objCompu = new Computadora("S400", 5, "HP", "Laptop");      
       
        System.out.println(objCompu.toString());  //"toString" retorna un texto o cadena
        objCompu.encender();
        
        
        Licuadora objLic = new Licuadora (3, 120, "GE", "Licuadora");
        objLic.encender();
        System.out.println(objLic.toString());
        
        
        Computadora arr[] = new Computadora[2];
        arr[0] = new Computadora ("re", 4, "HP", "Desktop");
        arr[1] = new Computadora ("mi", 6, "ASUS", "Laptop");
        for(int k=0;k< arr.length; k++){
            System.out.println(arr[k].toString());
        }        
        
        ManipulaElectronico me = new ManipulaElectronico();
        
    }   
}
