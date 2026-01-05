package nuevomain;
import java.util.Random;
import java.util.Scanner;

public class BatallaNaval {

        // Variables
        String[][] tablero = new String[5][5];
        public int barcoFila;
        public int barcoColumna;
        public int intentos;

        // Recorre el tablero
        public void iniciarTablero() {
            for (int i = 0; i < tablero.length; i++) {
                for (int j = 0; j < tablero[i].length; j++) {
                    tablero[i][j] = "-";
                    System.out.print(tablero[i][j] + " ");
                }
                System.out.println();
            }
        }

        // Pone un barquito aleatorio
        public void ubicarBarco() {
            Random r = new Random();
            barcoFila = r.nextInt(tablero.length);
            barcoColumna = r.nextInt(tablero.length);
        }

        // Valida la coordenada del usuario
        public void validarCoordenada(int x, int y) throws CoordenadaInvalidaException {
            if (x < 0 || x > 4 || y < 0 || y > 4) {
                throw new CoordenadaInvalidaException("Coordenadas Inválidas");
            }
        }

        // Actualiza el tablero
        public void mostrarTablero() {
            for (int i = 0; i < tablero.length; i++) {
                for (int j = 0; j < tablero[i].length; j++) {
                    System.out.print("[" + tablero[i][j] + "]");
                }
                System.out.println();
            }
        }

        public void mostrarTableroFinal() {
            System.out.println("Tablero Final:");
            tablero[barcoFila][barcoColumna] = "X";
            mostrarTablero();
        }

        public static void main(String[] args) {
            System.out.println();
            System.out.println("========= ¡Bienvenido a Batalla Naval! =========");
            System.out.println("Adivina la posición del barco en un tablero 5x5");
            BatallaNaval juego = new BatallaNaval();
            juego.iniciarTablero();
            juego.ubicarBarco();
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
                    juego.mostrarTablero();

                    if (x == juego.barcoFila && y == juego.barcoColumna) {
                        barcoHundido = true;
                        System.out.println("¡Felicidades! Hundiste el barco en " + intentos + " intentos");
                    } else {
                        juego.tablero[x][y] = "O";
                        System.out.println("Agua... Intenta nuevamente");
                    }
                } catch (CoordenadaInvalidaException e) {
                    System.out.println(e.getMessage());
                }
                System.out.println();
            }
            juego.mostrarTableroFinal();
        }
    }

