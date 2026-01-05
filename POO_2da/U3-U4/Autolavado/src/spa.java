import java.util.Scanner;

public class spa extends autolavado {  /*indicamos que esta clase hereda de otra*/
    protected String color;
    protected String tipo;
    protected double[] precios;
    protected String[] nombres;
    protected double totalAdicionales;


    /*Constructor*/
    public spa() {
        /*inicializamos los arreglos*/
        super();
        this.precios = new double[5];
        this.nombres = new String[5];
    }


    protected String[] nomProdSer() {
        //Arreglillo para guardar los nombres de productos adicionales
        String[] nombres = {"Encerado $50", "Pulido $100", "Eliminar Lluvia Ácida $80",
                "Anticongelante $60", "Aromatizante $30", "Abrillantador $55"};
        return nombres;
    }

    protected double[] preciosProdSer() {
        //Arreglillo para guardar los precios de productos adicionales
        double[] precios = {50.0, 100.0, 80.0, 60.0, 30.0, 55.0};
        return precios;
    }

    //Metodo para un menucito de los lavados y productos que ofrece el autolavado
    protected void menuProdServ() {
        Scanner sc = new Scanner(System.in);
        String[] nom = nomProdSer();
        double[] precios = preciosProdSer();

        /*primero llama este metodo, usamos super xq es un metodo de su clase papá*/
        super.registroAuto();

        //int tama = nombres.length;

        System.out.println("------------------------PRODUCTOS ADICIONALES-------------------------");
        //Mostrar opciones (reccorre el arreglo de 'nomProdSer')
        for (int i = 0; i < nom.length; i++) {
            System.out.println((i + 1) + "- " + nom[i]);
        }

        int op;
        do { System.out.print(">> Elige un producto (1-6 o 0 para finalizar): ");
            op = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            if (op >= 1 && op <= nom.length) {
                System.out.println("- Agregado: " + nom[op - 1]);
                totalAdicionales += precios[op - 1];
            } else if (op != 0) {
                System.out.println("Opción no válida, intenta de nuevo.");}
        } while (op != 0);

        System.out.println("----------------------------------------------------------------------");
        System.out.println("- Costo total de productos adicionales: $" + totalAdicionales);
    }

    /*prodServ [tam] = nom[op-1];
        System.out.println(prodServ[tam]);
        System.out.println();*/

        // Metodo para calcular el precio total incluyendo productos adicionales
        public void calcularTotal() {
            double total = precioL + totalAdicionales;
            System.out.println("- Total (lavado y productos adicionales): $" + total);
    }
}


