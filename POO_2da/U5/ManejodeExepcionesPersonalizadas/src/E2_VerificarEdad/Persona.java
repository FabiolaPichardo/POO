package E2_VerificarEdad;

public class Persona {
    int edad;
    public Persona() {
    }
    public Persona(int edad) {
        this.edad = edad;
    }

    public void verificarEdad() throws EdadNoValidaException {
        System.out.println("Edad mínima: 18 años");
        System.out.println("Tu edad: " + edad +" años");

        if (this.edad < 18) {
            throw new EdadNoValidaException(">> Lo siento, no puedes votar");
        } else {
            System.out.println(">> Edad válida, puedes votar :)");
        }
    }
}
