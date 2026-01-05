package E4_ContraseñaInsegura;

public class MainContrasena {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("===== CONTRSEÑA ======");
        //CASO INVÁLIDO
        try{
            Contrasena contrasena1 = new Contrasena();
            contrasena1.verificarContrasena("abc123");
        }catch (ContrasenaInseguraException e){
            System.out.println(e.getMessage());
        }

        System.out.println();
        //CASO VÁLIDO
        try{
            Contrasena contrasena2 = new Contrasena();
            contrasena2.verificarContrasena("TOabc123");
        }catch (ContrasenaInseguraException e){
            System.out.println(e.getMessage());
        }
    }
}
