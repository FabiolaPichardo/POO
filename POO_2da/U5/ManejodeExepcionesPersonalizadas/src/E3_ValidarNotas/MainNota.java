package E3_ValidarNotas;

public class MainNota {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("====== VALIDAR NOTA ======");
        //CASO INVÁLIDO
        try {
            Nota nota1 = new Nota();
            nota1.validarNota(12);
        }catch (NotaInvalidaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        //CASO VALIDO
        try {
            Nota nota2 = new Nota();
            nota2.validarNota(9.5);
        }catch (NotaInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }
}
