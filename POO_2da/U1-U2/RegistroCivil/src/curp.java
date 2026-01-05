import java.util.Scanner;

public class curp {
    public static void main(String[] args) {

        //Atributos para generar un CURP
        String nombre;
        String apellidoP;
        String apellidoM;
        String dia;
        String mes;
        String a;
        String estado;
        String sexo;
        String claveEntidad;
        StringBuilder curp;
        int i; //contador

        //solicitando datos
        Scanner leer = new Scanner(System.in);
        System.out.println();
        System.out.println("=== INTRODUSCA SUS DATOS PARA GENERAR SU CURP ===");
        System.out.print("Nombre: ");
        nombre = leer.nextLine().toUpperCase();
        System.out.print("Apellido Paterno: ");
        apellidoP = leer.nextLine().toUpperCase();
        System.out.print("Apellido Materno: ");
        apellidoM = leer.nextLine().toUpperCase();
        System.out.print("Dia de nacimiento (dd): ");
        dia = leer.nextLine().toUpperCase();
        System.out.print("Mes de nacimiento (mm): ");
        mes = leer.nextLine().toUpperCase();
        System.out.print("Año de nacimiento (aaaa): ");
        a = leer.nextLine().toUpperCase();
        System.out.print("Estado de nacimiento: ");
        estado = leer.nextLine().toUpperCase();
        System.out.print("Sexo (M/H): ");
        sexo = leer.nextLine().toUpperCase();

        switch (estado) {
            case "AGUASCALIENTES":
                claveEntidad = "AS";
                break;
            case "BAJA CALIFORNIA":
                claveEntidad = "BC";
                break;
            case "BAJA CALIFORNIA SUR":
                claveEntidad = "BS";
                break;
            case "CAMPECHE":
                claveEntidad = "CC";
                break;
            case "COAHUILA":
                claveEntidad = "CL";
                break;
            case "COLIMA":
                claveEntidad = "CM";
                break;
            case "CHIAPAS":
                claveEntidad = "CS";
                break;
            case "CHIHUAHUA":
                claveEntidad = "CH";
                break;
            case "CIUDAD DE MÉXICO":
                claveEntidad = "DF";
                break;
            case "DURANGO":
                claveEntidad = "DG";
                break;
            case "GUANAJUATO":
                claveEntidad = "GT";
                break;
            case "GUERRERO":
                claveEntidad = "GR";
                break;
            case "HIDALGO":
                claveEntidad = "HG";
                break;
            case "JALISCO":
                claveEntidad = "JC";
                break;
            case "MÉXICO":
                claveEntidad = "MC";
                break;
            case "MICHOACÁN":
                claveEntidad = "MN";
                break;
            case "MORELOS":
                claveEntidad = "MS";
                break;
            case "NAYARIT":
                claveEntidad = "NT";
                break;
            case "NUEVO LEÓN":
                claveEntidad = "NL";
                break;
            case "OAXACA":
                claveEntidad = "OC";
                break;
            case "PUEBLA":
                claveEntidad = "PL";
                break;
            case "QUERÉTARO":
                claveEntidad = "QT";
                break;
            case "QUINTANA ROO":
                claveEntidad = "QR";
                break;
            case "SAN LUIS POTOSÍ":
                claveEntidad = "SP";
                break;
            case "SINALOA":
                claveEntidad = "SL";
                break;
            case "SONORA":
                claveEntidad = "SR";
                break;
            case "TABASCO":
                claveEntidad = "TC";
                break;
            case "TAMAULIPAS":
                claveEntidad = "TS";
                break;
            case "TLAXCALA":
                claveEntidad = "TL";
                break;
            case "VERACRUZ":
                claveEntidad = "VZ";
                break;
            case "YUCATÁN":
                claveEntidad = "YN";
                break;
            case "ZACATECAS":
                claveEntidad = "ZS";
                break;
            default:
                claveEntidad = "XX";
                break;
        }

        //"formula" para armar el CURP
        curp = new StringBuilder(apellidoP.substring(0, 2) +
                apellidoM.substring(0, 1) +
                nombre.substring(0, 1) +
                a.substring(2) +
                mes +
                dia +
                sexo +
                claveEntidad);

        //apellido paterno
        for (i = 2; i < apellidoP.length(); i++) {
            if (apellidoP.charAt(i) != 'A' &&
                    apellidoP.charAt(i) != 'E' &&
                    apellidoP.charAt(i) != 'I' &&
                    apellidoP.charAt(i) != 'O' &&
                    apellidoP.charAt(i) != 'U') {
                curp.append(apellidoP.substring(i, i + 1));
                break;
            }
        }

        //apellido materno
        for (i = 1; i < apellidoM.length(); i++) {
            if (apellidoM.charAt(i) != 'A' &&
                    apellidoM.charAt(i) != 'E' &&
                    apellidoM.charAt(i) != 'I' &&
                    apellidoM.charAt(i) != 'O' &&
                    apellidoM.charAt(i) != 'U') {
                curp.append(apellidoM.substring(i, i + 1));
                break;
            }
        }

        //nombre
        for (i = 1; i < nombre.length(); i++) {
            if (nombre.charAt(i) != 'A' &&
                    nombre.charAt(i) != 'E' &&
                    nombre.charAt(i) != 'I' &&
                    nombre.charAt(i) != 'O' &&
                    nombre.charAt(i) != 'U') {
                curp.append(nombre.substring(i, i + 1));
                break;
            }
        }
        System.out.println();
        System.out.println("Su CURP es: " + curp);
    }
}
