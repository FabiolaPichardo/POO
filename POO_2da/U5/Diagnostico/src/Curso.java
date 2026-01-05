public class Curso {
    double[] notas;

    public Curso(double[] notas) {
        this.notas = notas;
    }
    public void calcularPromedio(){
        double suma = 0;
        double promedio = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        promedio = suma / notas.length;
        System.out.println("Promedio del curso: " + promedio);
    }
    public void clasisficar(double promedio){
        if(promedio >= 9){
            System.out.println("Excelente");
        }else if(promedio >= 7 && promedio < 9){
            System.out.println("Bueno");
        }else if(promedio >= 5 && promedio < 7){
            System.out.println("Suficiente");
        }else if(promedio < 5){
            System.out.println("Insuficiente");
        }
    }
}
