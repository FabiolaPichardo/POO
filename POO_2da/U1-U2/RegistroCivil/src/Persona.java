import java.sql.SQLOutput;
import java.util.Scanner; //importar la clase Scanner

//Atributos
public class Persona {
    public String nombre;
    public String ap1;
    public String ap2;
    public String d;
    public String m;
    public String a;
    public String estado;
    public String sexo;
    StringBuilder curp;

    //constructor
    public Persona (){
    }

    /*METODO PARA SOLICITAR DATOS
    * en este no hace falta retornar nada porque ya estamos haciendo
    * referencia a los atributos de esta clase al usar la palabra 'this'*/
    public void solicitarDatos(){
        Scanner leer = new Scanner(System.in);
        System.out.println();
        System.out.println("-----INGRESA LOS DATOS SOLICITADOS-----");
        System.out.print("Nombre: ");
        this.nombre= leer.nextLine().toUpperCase();
        System.out.print("Apellido Paterno: ");
        this.ap1= leer.nextLine().toUpperCase();
        System.out.print("Apellido Materno: ");
        this.ap2= leer.nextLine().toUpperCase();
        System.out.print("Dia de nacimiento (dd): ");
        this.d= leer.nextLine().toUpperCase();
        System.out.print("Mes de nacimiento (mm): ");
        this.m= leer.nextLine().toUpperCase();
        System.out.print("Año de nacimiento (aaaa): ");
        this.a= leer.nextLine().toUpperCase();
        System.out.print("Estado de nacimiento: ");
        this.estado= leer.nextLine().toUpperCase();
        System.out.print("Sexo (H/M): ");
        this.sexo= leer.nextLine().toUpperCase();
    }

    /*METODO PARA ASIGNAR LA CLAVE DE ESTADO
    * Este sí retorna: claveEntidad que es un String, le
    * colocamos la referencia this para que use el atributo estado*/
    public String claveEstado(){
        String claveEntidad;
        switch(this.estado){
            case "AGUASCALIENTES": claveEntidad = "AS"; break;
            case "BAJA CALIFORNIA": claveEntidad = "BC"; break;
            case "BAJA CALIFORNIA SUR": claveEntidad = "BS"; break;
            case "CAMPECHE": claveEntidad = "CC"; break;
            case "COAHUILA": claveEntidad = "CL"; break;
            case "COLIMA": claveEntidad = "CM"; break;
            case "CHIAPAS": claveEntidad = "CS"; break;
            case "CHIHUAHUA": claveEntidad = "CH"; break;
            case "CIUDAD DE MÉXICO": claveEntidad = "DF"; break;
            case "DURANGO": claveEntidad = "DG"; break;
            case "GUANAJUATO": claveEntidad = "GT"; break;
            case "GUERRERO": claveEntidad = "GR"; break;
            case "HIDALGO": claveEntidad = "HG"; break;
            case "JALISCO": claveEntidad = "JC"; break;
            case "MÉXICO": claveEntidad = "MC"; break;
            case "MICHOACÁN": claveEntidad = "MN"; break;
            case "MORELOS": claveEntidad = "MS"; break;
            case "NAYARIT": claveEntidad = "NT"; break;
            case "NUEVO LEÓN": claveEntidad = "NL"; break;
            case "OAXACA": claveEntidad = "OC"; break;
            case "PUEBLA": claveEntidad = "PL"; break;
            case "QUERÉTARO": claveEntidad = "QT"; break;
            case "QUINTANA ROO": claveEntidad = "QR"; break;
            case "SAN LUIS POTOSÍ": claveEntidad = "SP"; break;
            case "SINALOA": claveEntidad = "SL"; break;
            case "SONORA": claveEntidad = "SR"; break;
            case "TABASCO": claveEntidad = "TC"; break;
            case "TAMAULIPAS": claveEntidad = "TS"; break;
            case "TLAXCALA": claveEntidad = "TL"; break;
            case "VERACRUZ": claveEntidad = "VZ"; break;
            case "YUCATÁN": claveEntidad = "YN"; break;
            case "ZACATECAS": claveEntidad = "ZS"; break;
            default: claveEntidad = "XX"; break;
        }
        return claveEntidad;
    }


    /*METODO PARA GENERAR YA TODO EL CURP DE UNA
    * le damos como parámetro la claveEntidad para que sepa que onda con este dato depues*/
    public StringBuilder generarCurp(String claveEntidad) {
        int i;
        StringBuilder curp;
        curp = new StringBuilder(this.ap1.substring(0, 2) +
                this.ap2.substring(0, 1) +
                this.nombre.substring(0, 1) +
                this.a.substring(2) +
                this.m +
                this.d +
                this.sexo +
                claveEntidad);

        for (i = 2; i < this.ap1.length(); i++) {
            if (this.ap1.charAt(i) != 'A' &&
                    this.ap1.charAt(i) != 'E' &&
                    this.ap1.charAt(i) != 'I' &&
                    this.ap1.charAt(i) != 'O' &&
                    this.ap1.charAt(i) != 'U') {
                curp.append(this.ap1.substring(i, i + 1));
                break;
            }
        }

        for (i = 1; i < this.ap2.length(); i++) {
            if (this.ap2.charAt(i) != 'A' &&
                    this.ap2.charAt(i) != 'E' &&
                    this.ap2.charAt(i) != 'I' &&
                    this.ap2.charAt(i) != 'O' &&
                    this.ap2.charAt(i) != 'U') {
                curp.append(this.ap2.substring(i, i + 1));
                break;
            }
        }

        for (i = 1; i < this.nombre.length(); i++) {
            if (this.nombre.charAt(i) != 'A' &&
                    this.nombre.charAt(i) != 'E' &&
                    this.nombre.charAt(i) != 'I' &&
                    this.nombre.charAt(i) != 'O' &&
                    this.nombre.charAt(i) != 'U') {
                curp.append(this.nombre.substring(i, i + 1));
                break;
            }
        }
        return curp;
    }


/*METODO MAIN PARA JUNTAR LOS MÉTODOS E IMPRIMIR EL CURP*/
    public static void main(String[] args) {
        Persona obj = new Persona();             //objeto de la clase persona
        String clave, curp;                      //variables que va a retornar
        obj.solicitarDatos();                    //primero pedira los datos
        clave = obj.claveEstado();               //luego obtiene la clave de estado
        curp = String.valueOf(obj.generarCurp(clave));  //y despues arma el CURP
        System.out.println();
        System.out.println("Clave generada: "+curp);    //al final lo imprime

    }
}
