/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ismael Colin
 */
    import java.util.Scanner;

public class RegistroUsuarios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedir datos al usuario
        System.out.println("Ingrese su nombre:");
        String nombre = scanner.nextLine();

        System.out.println("Ingrese su correo electronico:");
        String correo = scanner.nextLine();

        System.out.println("Ingrese su contrasena:");
        String contraseña = scanner.nextLine();

        System.out.println("Ingrese su edad:");
        int edad = scanner.nextInt();

        // Crear el objeto usuario
        Usuario usuario = new Usuario(nombre, correo, contraseña, edad);

        // Intentar registrar al usuario y manejar excepciones
        try {
            usuario.registrarUsuario();
        } catch (EdadInvalidaException e) {
            System.out.println(e.getMessage());
        } catch (ContraseñaInseguraException e) {
            System.out.println(e.getMessage());
        } catch (CorreoInvalidoException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}


