package PACKAGE_NAME.Automotriz;
import java.util.Scanner;

public class Agencia {

    // Atributos
    private int agencia;
    private double totalVentas;
    private int totalMeses;
    private double promedioAnual;
    private double totalVentasAgencia;
    private int mes;
    private int agenciaMayorVenta;
    private double mayorVenta;

    Scanner leer = new Scanner(System.in);

    // Constructor
    public Agencia() {}

    // Arreglo de los nombres de las agencias
    int[] agencias = {1, 2, 3};
    String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

    // Matriz de las ventas de las agencias en los 12 meses del año
    double[][] ventas = {
            {1000.50, 1200, 1500.60, 13700.56, 1600.00, 1700, 1400, 1100, 1800, 1900.33, 2000, 2100}, // Lomas
            {900.80, 15000, 1100, 950, 1200, 1350.78, 1600, 15250.25, 1400, 1750, 19800.30, 2100.54},  // Perisur
            {800.00, 950, 1200, 1000.99, 1300.00, 1500, 17040.54, 1300, 1600, 1850, 1950.51, 21000.25}   // Oriente
    };

    // Mostrar ventas de las agencias durante cada mes
    public void mostrarVentas() {
        System.out.println("¿DE QUÉ AGENCIA DESEA CONSULTAR LA ÚLTIMA VENTA ANUAL?");
        System.out.print("Seleccione una opción |1. Lomas| 2. Perisur| 3. Oriente| 4. Todas| --> ");
        this.agencia = leer.nextInt();

        if (this.agencia >= 1 && this.agencia <= 3) {
            System.out.println(">>Ventas de la agencia " + agencias[agencia - 1] + ":");
            for (int mes = 0; mes < 12; mes++) {
                System.out.println(meses[mes] + ": " + ventas[agencia - 1][mes]);
            }
        } else if (this.agencia == 4) {
            for (int i = 0; i < 3; i++) {
                System.out.println("Ventas de la agencia " + agencias[i] + ":");
                for (int mes = 0; mes < 12; mes++) {
                    System.out.println(meses[mes] + ": $" + ventas[i][mes]);
                }
            }
        } else {
            System.out.println("Opción no válida.");
        }
    }

    // Promedio anual de ventas entre todas las agencias
    public void promedioAnual() {
        this.totalVentas = 0;
        this.totalMeses = 12 * 3;

        for (int i = 0; i < 3; i++) {
            for (int mes = 0; mes < 12; mes++) {
                totalVentas += ventas[i][mes];
            }
        }
        this.promedioAnual = totalVentas / totalMeses;
        System.out.println("PROMEDIO DE LA VENTA ANUAL ENTRE LAS 3 AGENCIAS: $" + this.promedioAnual);
    }


    // Promedio de ventas por agencia
    public void promedioPorAgencia() {
        System.out.print("Selecciona la agencia para calcular su promedio de venta anual |1. Lomas| 2. Perisur| 3. Oriente| --> ");
        this.agencia = leer.nextInt();

        if (this.agencia >= 1 && this.agencia <= 3) {
            this.totalVentasAgencia = 0;
            for (int mes = 0; mes < 12; mes++) {
                totalVentasAgencia += ventas[agencia - 1][mes];
            }
            double promedio = totalVentasAgencia / 12;
            System.out.println("PROMEDIO DE VENTA ANUAL DE LA AGENCIA " + agencias[agencia - 1] + ": $" + promedio);
        } else {
            System.out.println("Opción no válida.");
        }
    }

    // Agencia con el monto mayor de ventas en un mes determinado
    public void mayorVentaMes() {
        System.out.print("Introduce el número del mes a consultar la mayor venta (de 1 a 12): ");
        this.mes = leer.nextInt();

        if (this.mes >= 1 && this.mes <= 12) {
            this.agenciaMayorVenta = 0;
            this.mayorVenta = ventas[0][mes - 1];

            for (int i = 1; i < 3; i++) {
                if (ventas[i][mes - 1] > mayorVenta) {
                    mayorVenta = ventas[i][mes - 1];
                    agenciaMayorVenta = i;
                }
            }
            System.out.println("LA AGENCIA CON MAYOR VENTA EN " + meses[mes - 1] + " ES LA AGENCIA " + agencias[agenciaMayorVenta] + " con $" + mayorVenta);
        } else {
            System.out.println("Mes no válido");
        }
    }
}

