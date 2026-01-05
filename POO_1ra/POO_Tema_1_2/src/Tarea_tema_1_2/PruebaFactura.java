package Tarea_tema_1_2;

public class PruebaFactura {

    public static void main(String[] args) {
        
        Factura facturar = new Factura("23280665", "Tornillos", 25, 4.50);
        Factura facturarPrecioNegativo = new Factura("23280665", "Tornillos", 25, -4.50);
        
        System.out.println("Factura 1, método sin parametros");  
        System.out.println("_____________________________________");
        System.out.println("____________ FERRETERIA _____________");
        System.out.println("Total de Piezas: "+facturar.getTotalPiezas());
        System.out.println("Precio por pieza: $"+ facturar.getPrecio());
        System.out.println("Total de Piezas de precio negativo: "+facturarPrecioNegativo.getTotalPiezas());
        System.out.println("Precio por pieza: $"+ facturarPrecioNegativo.getPrecio());              
        System.out.println("-------------------------------------");
        System.out.print("TOTAL: $");
        System.out.println();
        System.out.println(facturar.obtenerMontoFacturaSinParametros());
        
        System.out.println();
        System.out.println("Factura 2, método con parametros");        
        int miTotalPiezas = facturar.getTotalPiezas(); // 25
        double miPrecio = facturar.getPrecio(); // 4.50
        System.out.println("_____________________________________");
        System.out.println("____________ FERRETERIA _____________");
        System.out.println("Total de Piezas: "+facturar.getTotalPiezas());
        System.out.println("Precio por pieza: $"+ facturar.getPrecio());
        System.out.println("Total de Piezas de precio negativo: "+facturarPrecioNegativo.getTotalPiezas());
        System.out.println("Precio por pieza: $"+ facturarPrecioNegativo.getPrecio());       
        System.out.println("-------------------------------------");
        System.out.print("TOTAL: $");        
        System.out.println(facturar.obtenerMontoFactura(miTotalPiezas, miPrecio));
    }

}
    
