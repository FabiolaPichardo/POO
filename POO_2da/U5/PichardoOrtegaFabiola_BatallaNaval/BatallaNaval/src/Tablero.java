import java.util.Random;
import java.util.Scanner;

public class Tablero {

    String[][] tablero = new String[5][5];
    public int barcoFila;
    public int barcoColumna;

    public void iniciarTablero() {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = "-";
            }
        }
    }
    public void ubicarBarco() {
        Random r = new Random();
        barcoFila = r.nextInt(tablero.length);
        barcoColumna = r.nextInt(tablero.length);
    }
    public void validarCoordenada(int x, int y) throws CoordenadaInvalidaException {
        if (x < 0 || x > 4 || y < 0 || y > 4) {
            throw new CoordenadaInvalidaException("Coordenadas Inválidas");
        }
    }

    public void mostrarTablero() {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println();
        System.out.println("========= ¡Bienvenido a Batalla Naval! =========");
        System.out.println("Adivina la posición del barco en un tablero 5x5");

        Tablero juego = new Tablero();
        juego.iniciarTablero();
        juego.ubicarBarco();
        juego.mostrarTablero();
        int intentos = 0;
        boolean barcoHundido = false;
        Scanner leer = new Scanner(System.in);

        while (!barcoHundido) {
            System.out.print("Ingresa la fila (de 0-4): ");
            int x = leer.nextInt();
            System.out.print("Ingresa la columna (de 0-4): ");
            int y = leer.nextInt();

            try {
                juego.validarCoordenada(x, y);
                intentos++;

                if (x == juego.barcoFila && y == juego.barcoColumna) {
                    barcoHundido = true;
                    System.out.println("¡Felicidades! Hundiste el barco en " + intentos + " intentos");
                    juego.tablero[x][y] = "X";
                } else {
                    juego.tablero[x][y] = "O"; 
                    System.out.println("Agua... Intenta nuevamente");
                }

                juego.mostrarTablero();
            } catch (CoordenadaInvalidaException e) {
                System.out.println(e.getMessage());
            }
            System.out.println();
        }
    }
}
