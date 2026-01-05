
import java.util.regex.Matcher;
import java.util.regex.Pattern;



/**
 *
 * @author Ismael Colin
 */
public class Usuario {
    private String nombre;
    private String correo;
    private String contraseña;
    private int edad;

    public Usuario(String nombre, String correo, String contraseña, int edad) {
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.edad = edad;
    }

    // Método de validación para el correo
    public void validarCorreo() throws CorreoInvalidoException {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(correo);
        if (!matcher.matches()) {
            throw new CorreoInvalidoException("Correo electrónico no válido");
        }
    }

    // Método de validación para la contraseña
    public void validarContraseña() throws ContraseñaInseguraException {
        if (contraseña.length() < 8 || !contraseña.matches(".*[A-Z].*") || !contraseña.matches(".*[0-9].*")) {
            throw new ContraseñaInseguraException("La contraseña debe tener al menos 8 caracteres, incluyendo una mayúscula y un número.");
        }
    }

    // Método de validación para la edad
    public void validarEdad() throws EdadInvalidaException {
        if (edad < 18) {
            throw new EdadInvalidaException("La edad mínima para registrarse es 18 años.");
        }
    }

    // Método para registrar al usuario
    public void registrarUsuario() throws EdadInvalidaException, ContraseñaInseguraException, CorreoInvalidoException {
        validarEdad();
        validarCorreo();
        validarContraseña();
        System.out.println("Usuario registrado exitosamente.");
    }
}
  

