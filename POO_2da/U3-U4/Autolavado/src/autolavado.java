import java.util.ArrayList;
import java.util.Scanner;

public class autolavado {

    protected String placa;
    protected String modelo;
    protected int tipoL;
    protected String horaE;
    protected String horaS;
    protected double precioL;
    Scanner sc = new Scanner(System.in);

    //Constructor
    public autolavado(){
    }

    //Enlista los tipos de lavado
    protected ArrayList nombresLavado(){
        ArrayList<String> nombresLavado = new ArrayList<String>();
        nombresLavado.add("Nombre: Lavado | Precio: $70 | Tiempo 30 minutos");
        nombresLavado.add("Nombre: Lavado jabón con cera | Precio: $120 | Tiempo 40 minutos");
        nombresLavado.add("Nombre: Lavado y encerado | Precio: $200 | Tiempo 60 minutos");
        return nombresLavado;
    }

    // Calcula la hora de salida según el tipo de lavado y la hora de entrada
    protected String calcularTiempo(String he, int tl){
        String[] hora = he.split(":");
        int hr = Integer.parseInt(hora[0]);   /*pasar de String a enteros para la hora*/
        int min = Integer.parseInt(hora[1]);
        int tiempo = 0;
        // Asignación del tiempo según el tipo de lavado 'tl'
        switch (tl){
            case 1: tiempo = min +30;
                break;
            case 2: tiempo = min +40;
                break;
            case 3: tiempo = min +60;
                break;
        }
        //Aqui se configura el formatito de la hora
        if(tiempo>=60){
            hr+= tiempo / 60;
            min = tiempo % 60;
        } else{
            min = tiempo;
        }
        if(min<10){
            return hr+":0"+min;
        } else{return hr+":"+min;}
    }

    // Muestra los precios y calcula el total con IVA
    protected void precio(int tipoL){
        /*evaluamos el tipo de lavado*/
        double precio=0;
        double iva;
        double total=0;

        switch (tipoL){
            case 1: precio = 70;
            break;
            case 2: precio = 120;
            break;
            case 3: precio = 200;
            break;
        }
        iva= precio *0.16;
        total= precio+iva;

        // Mostrar desglose
        System.out.println("Precio del lavado: $"+precio);
        System.out.println("IVA: $ "+iva);
        System.out.println("Total lavado: $"+total);
    }

    // Se registra el vehiculo y se calculan los precios
    protected void registroAuto(){
        // Solicitar datos del auto
        System.out.print("Número de placa: ");
        placa = sc.nextLine();
        System.out.print("Modelo: ");
        modelo = sc.nextLine();

        System.out.println("------------------------- Lavados disponibles -------------------------");
        // Mostrar tipos de lavado
        ArrayList<String> nlavado = nombresLavado();
        for(int i = 0; i < nlavado.size(); i++){
            System.out.println(i+1+"- "+nlavado.get(i));
        }

        // Solicitar tipo de lavado
        System.out.print(">>Tipo de lavado a elegir (1-3): ");
        tipoL = sc.nextInt();
        sc.nextLine();  // Limpiar buffer. Este lo ponemos porque cuando damos enter se toma ese enter como el String a leer, por eso de repente no se lee nada */

        // Solicitar hora de entrada
        System.out.print("- Hora de Entrada (hh:mm): ");
        horaE = sc.nextLine();

        // Calcular hora de salida y mostrar total
        horaS = calcularTiempo(horaE, tipoL);
        System.out.println("- Hora de salida: "+horaS);

        // Calcular y mostrar precio
        System.out.println("------------------------------------------------------------------------");
        precio(tipoL);
    }
}