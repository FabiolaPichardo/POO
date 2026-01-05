package Control;

import Base_datos.BD_Alumno;
import Base_datos.File_Alumno;
import java.util.regex.Pattern;
import java.io.*;

public class Ctrl_Alumno {

    public Ctrl_Alumno() {
    }

    public int[] getValidarInfo(String idalu, String nom, String ap,
            String am, String fechaNac, String idjefe) {
       
        int[] ok = new int[2];
        ok[0] = 0;
        ok[1] = 0;

        //VALIDAR ID ALUMNO
        ok[0] = this.validarNumero(idalu);
        ok[1] = 1; // ID ALUMNO
        if (ok[0] != 0) //SI HAY ERRORES
        {
            return ok;
        }

        //VALIDAR NOMBRE
        ok[0] = this.validarString(nom);
        ok[1] = 2; // NOMBRE
        if (ok[0] != 0) //SI HAY ERRORES
        {
            return ok;
        }

        //VALIDAR APELLIDO PATERNO
        ok[0] = this.validarString(ap);
        ok[1] = 3; // APELLIDO PATERN
        if (ok[0] != 0) //SI HAY ERRORES
        {
            return ok;
        }

        //VALIDAR APELLIDO MATERNO
        ok[0] = this.validarString(am);
        ok[1] = 4; // APELLIDO MATERNO
        if (ok[0] != 0) //SI HAY ERRORES
        {
            return ok;
        }      

        //VALIDAR FECHA DE NACIMIENTO
        ok[0] = this.validarFecha(fechaNac);
        ok[1] = 5; // HORA DE ENTRADA
        if (ok[0] != 0) //SI HAY ERRORES
        {
            return ok;
        }

        //VALIDAR HORA DE SALIDA
        ok[0] = this.validarNumero(idjefe);
        ok[1] = 6; // HORA DE SALIDA
        if (ok[0] != 0) //SI HAY ERRORES
        {
            return ok;
        }

    
        if (ok[0] == 0) {
            ok[1] = 7; //SI HAY UN ERROR EN EL ARCHIVO
            try {
                //AQUI SE VA A ENVIAR LOS DATOS PARA QUE SE GUARDEN
                File_Alumno objF = new File_Alumno();
                ok[0] = objF.getAltaMedico(idalu, nom, ap, am, fechaNac, idjefe);
            } catch (IOException e) {
                ok[0] = 3; //ERROR: NO EXISTE EL ARCHIVO
            }

        }
        return ok;
    }

    private int validarFecha(String txt) {
        /* FECHAS PERMITIDAS:   Dia/Mes/Año  16/12/2005*/
        String patron;
        int x = 0, k = 0;
        patron = "^(?:3[01]|[12][0-9]|0?[1-9])([\\-/.])(0?[1-9]|1[1-2])\\1\\d{4}$";

        if (txt.length() != 0) {
            if (Pattern.compile(patron).matcher(txt).matches()) {
                k++;
            }
        } else {
            return 1; //ERROR: NO DEBE DE ESTAR VACIO EL CAMPO
        }
        x++;

        if (k == x) {
            return 0; //NO HAY ERRORES
        } else {
            return 2; //ERROR: EL FORMATO ES INCORRECTO
        }
    }

    private int validarString(String txt) {
        String[] r;
        int x = 0, k = 0;
        r = txt.split("\\s");
        while (x < r.length) {
            if (r[x].length() != 0) {
                //HAY ALGO
                if (Pattern.compile("^[a-zA-Z\\s]+{2,254}").matcher(r[x]).matches()) {
                    k++;
                }
            } else {
                return 1; //ERROR: NO DEBE ESTAR VACIO
            }
            x++;
        }
        if (k == x) {
            return 0; //NO HAY ERRORES
        } else {
            return 2; //ERROR: DEBES DE TECLEAR SOLO LETRAS  
        }
    }

    private int validarNumero(String txt) {
        int c = 0, g;

        if (txt.length() == 0) {
            return 1; //ERROR: DEBE LLENAR EL CAMPO
        } else {
            //SI HAY ALGO
            if (txt.length() >= 8 && txt.length() <= 10) {
                for (g = 0; g < txt.length(); g++) {
                    if (txt.charAt(g) >= '0' && txt.charAt(g) <= '9') {
                        c++;
                    }
                }
                if (c == txt.length()) {
                    return 0; // NO HAY ERRORES
                } else {
                    return 3; //ERROR: VERIFICA QUE SEAN NUMEROS              
                }
            } else {
                return 2; // ERROR: VERIFICA QUE SEAN DE 8 NUMEROS
            }
        }
    }
    
   

    public String[][] getInfo() {
        BD_Alumno query = new BD_Alumno();
        return query.getInfo();
    }

    public String[][] getInfoFile() {
        try {
            File_Alumno objF = new File_Alumno();
            return objF.getInfo();
        } catch (IOException e) {
            return null;
        }

    }

}
