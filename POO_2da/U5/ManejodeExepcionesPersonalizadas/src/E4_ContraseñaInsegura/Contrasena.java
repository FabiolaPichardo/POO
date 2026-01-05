package E4_ContraseñaInsegura;

public class Contrasena {

    public void verificarContrasena(String contrasena) throws ContrasenaInseguraException {
        System.out.println("Requisitos: Mínimo 8 caracteres y una letra mayúscula");
        System.out.println("Su contraseña: " + contrasena);

        if (contrasena.length() < 8 || !contrasena.matches(".*[A-Z].*")) {
            throw new ContrasenaInseguraException(">> Contraseña Insegura :(");
        } else {
            System.out.println(">> Contraseña Segura :)");
        }
    }
}
