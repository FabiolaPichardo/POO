package PACKAGE_NAME.Automotriz;
public class Principal {

        public static void main(String[] args) {
            System.out.println();
            System.out.println("================= EMPRESA AUTOMOTRIZ DE LA CIUDAD X =================");
            System.out.println();

            Agencia objAgencia = new Agencia();
            objAgencia.mostrarVentas();
            System.out.println();
            objAgencia.promedioAnual();
            System.out.println();
            objAgencia.promedioPorAgencia();
            System.out.println();
            objAgencia.mayorVentaMes();

        }
}
