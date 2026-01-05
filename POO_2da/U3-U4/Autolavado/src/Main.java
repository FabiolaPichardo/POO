public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("=================== HOLA! BIENVENIDO AL AUTOLAVADO ===================");

        // Crear objetos de la clase spa
        spa auto1 = new spa();
        spa auto2 = new spa();
        spa auto3 = new spa();
        System.out.println();

        // Registrar los autos
        System.out.println("**** Registro del Auto 1 ****");
        auto1.menuProdServ();
        auto1.calcularTotal();
        System.out.println();

        System.out.println("**** Registro del Auto 2 ****");
        auto2.menuProdServ();
        auto2.calcularTotal();
        System.out.println();

        System.out.println("**** Registro del Auto 3 ****");
        auto3.menuProdServ();
        auto3.calcularTotal();

    }
}
