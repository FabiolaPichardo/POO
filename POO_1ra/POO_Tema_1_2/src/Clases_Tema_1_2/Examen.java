package tema_1_2;

public class Examen {

    public static void main(String[] args) {
        int num, f, r, s;
        System.out.println("Numero: ");
        num = Read.datoInt();
        s = 1;
        if (num < 0) {
            s = -1;
            num *= s;
        }
        f = 2;
        r = num;
        while(f <= r){
        if (r % f == 0) {
            r /= f;
            System.out.printf("%d\n", f);
        } else {
            f++;
        }
    }

    System.out.printf ("%d\n", r*s);
    }
    
}
