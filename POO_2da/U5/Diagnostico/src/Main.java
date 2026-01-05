import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println();

        // 1 | Clases y encapsulamiento ________________________________________________________________
        System.out.println("--- 1. INFORMACION DEL EMPLEADO ---");

        Empleado emp1 = new Empleado("Fabiola Pichardo Ortega", 18, 1500);
        emp1.mostrarInfo();

        Empleado emp2 = new Empleado();
        emp2.setNombre("Peter Dumbar King");
        emp2.setEdad(25);
        emp2.setSalario(1500);
        emp2.mostrarInfo();

        System.out.println();


        // 2 | Manejo de una lista de Estuduantes ______________________________________________________
        String[] nomEst = {"Fulano 1", "Fulano 2", "Fulano 3", "Fulano 4", "Fulano 5"};
        double[] notaEst = {10.0, 4.0, 9.0, 5.5, 8.0 };

        System.out.println("--- 2. LISTA DE ALUMNOS ---");
        for (int n=0; n<nomEst.length; n++) {
                System.out.print(n+1 + ") Nombre: "+ nomEst[n] + " | Nota: "+ notaEst[n]);

                if(notaEst[n] >= 6){
                    System.out.println(" | Estado: Aprobado");
                }else{
                    System.out.println(" | Estado: Reprobado");
                }
            }
        System.out.println();


        // 3 | Contador de numeros positivos y negativos ________________________________________________
        System.out.println("--- 3. CONTADOR ---");
        int[] enteros = {-1, 10, -28, 49, 23, -17, 5, 18, 24, -69};

        System.out.print("Numeros: ");
        for (int n=0; n<enteros.length; n++) {
            System.out.print(enteros[n]+", ");
        }
        System.out.println();
        Contador cont = new Contador(enteros); //instancia que reciba el arreglo
        cont.contarPositivosYNegativos();
        System.out.println();


        // 4 | Suma de numeros impares en un arreglo ____________________________________________________________
        System.out.println("--- 4. SUMAR LOS NUMEROS IMPARES ----");
        int[] nums = new int[10];
        Random random = new Random();

        System.out.print("Numeros: ");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(100);   //llenar arreglo
            System.out.print(nums[i] +", ");
            }
        System.out.println();
        NumeroImpares impares = new NumeroImpares(nums);
        impares.contarImpares();
        System.out.println();


        // 5 | Pomedio de notas y clasificación _________________________________________________________________
        System.out.println("----- 5. CURSO -----");
        double[] notas = {9.7, 10, 9.3, 8.8, 9.2 };

        System.out.print("Notas del curso: ");
        for (int n=0; n<notas.length; n++) {
            System.out.print(notas[n]+", ");
        }
        System.out.println();
        Curso curso1 = new Curso(notas);
        curso1.calcularPromedio();
        System.out.println();


        // 6 | Busqueda de un numero en un arreglo _______________________________________________________________
        System.out.println("--- 6. BUSQUEDA DE UN NUMERO ---");
        int[] numeritos = {162, 328, 244, 148, 362, 741, 861, 267, 919, 1004} ;

        /*System.out.print("Numeros: ");
        for (int n=0; n<numeritos.length; n++) {
            System.out.print(numeritos[n]+", ");
        }
        System.out.println();*/
        Buscador buscador = new Buscador(numeritos);

        Scanner leer = new Scanner(System.in);
        System.out.print("Ingresa el numero que buscas: ");
        int n = leer.nextInt();
        buscador.buscarNumero(n);
        System.out.println();


    }
}
