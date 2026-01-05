package tema_1_2;

import java.io.*;

public class Read {

    /**
     * La función info: leer un texto y lo regresa.
     *
     * @return un texto
     */
    public static String info() {
        PrintStream w = System.out;
        PrintStream e = System.err;
        String dato = "";
        try {//va el codigo que pueda lanzar(throw) un error
            InputStreamReader isr = new InputStreamReader(System.in);
            BufferedReader br = new BufferedReader(isr);
            w.println("Introduce un dato: ");
            dato = br.readLine();
        } catch (IOException k) {//va el manejo del error que pueda suceder
            e.println(k.getMessage());
        }
        return dato;
    }

    /**
     * Función datoShort: Retorna un entero corto despues que ha leido un
     * numero.
     *
     * @return el entero corto
     */
    public static short datoShort() {
        try {
            return Short.parseShort(info());
        } catch (NumberFormatException e) {
            return Short.MIN_VALUE;
        }
    }

    /**
     * Función datoLong: Retorna un entero largo despues que ha leido un numero.
     *
     * @return el entero largo
     */
    public static long datoLong() {
        try {
            return Long.parseLong(info());
        } catch (NumberFormatException e) {
            return Long.MIN_VALUE;
        }
    }

    /**
     * Función datoInt: Retorna un entero despues que ha leido un numero.
     *
     * @return el entero
     */
    public static int datoInt() {
        try {
            return Integer.parseInt(info());
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    /**
     * Función datoFloat: Retorna un real simple despues que ha leido un numero.
     *
     * @return un real simple
     */
    public static float datoFloat() {
        try {
            return Float.parseFloat(info());
        } catch (NumberFormatException e) {
            return Float.NaN;
        }
    }

    /**
     * Función datoDouble: Retorna un real de doble precision despues que se ha
     * leido un numero.
     *
     * @return un real de doble precision
     */
    public static double datoDouble() {
        try {
            return Double.parseDouble(info());
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    /**
     * Funcion datoString: Retorna una cadena de texto valida
     *
     * @return texto
     */
    public static String datoString() {
        int k, c;
        String d = info();
        c = 0;
        k = 0;
        while (k < d.length()) {
            if ((d.charAt(k) >= 'a' && d.charAt(k) <= 'z')
                    || (d.charAt(k) >= 'A' && d.charAt(k) <= 'Z')) {
                c++;
            }
            k++;
        }

        if (c == d.length()) {
            return d;
        } else {
            return "Error,\"" + d + "\" tiene caracteres no permitidos";
        }
    }

    /**
     * Función datoReal: Retorna una cadena con un punto decimal valido.
     *
     * @return texto
     */
    public static String datoReal() {
        String d = info();
        int p = 0, c = 0, pto = 0;

        while (p < d.length()) {
            if (d.charAt(p) >= '0' && d.charAt(p) <= '9') {
                c++;
            } else if (d.charAt(p) == '.') {
                pto++;
                c++;
            }

            p++;
        }

        if (pto == 0) {
            return "El numero no tiene punto decimal";
        } else {
            if (c == d.length() && pto == 1) {
                return d;
            } else {
                return "Error,\"" + d + "\" tiene mas de un punto decimal";
            }
        }
    }

}
