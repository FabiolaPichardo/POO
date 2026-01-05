package Interface_02;

public class ManipulaElectronico <T>{
    public void verificarInstancia(T a){
        
        if(a instanceof Computadora)
        {
         ((Computadora)a).encender();
        }
        else{
        if (a instanceof Licuadora)
        {
         Licuadora obj = (Licuadora)a;
         obj.encender();
        }
        }
    }
}
