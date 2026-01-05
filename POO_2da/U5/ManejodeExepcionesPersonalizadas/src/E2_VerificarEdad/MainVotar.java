package E2_VerificarEdad;

public class MainVotar {

    public static void main(String[] args) {
        System.out.println();
        System.out.println("======= VOTACIONES ======");
        //CASO INVALIDO
        try {
            Persona persona1 = new Persona(16);
            persona1.verificarEdad();
        } catch (EdadNoValidaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        //CASO VÁLIDO
        try {
            Persona persona2 = new Persona(19);
            persona2.verificarEdad();
        } catch (EdadNoValidaException e) {
            System.out.println(e.getMessage());
        }
    }
}
