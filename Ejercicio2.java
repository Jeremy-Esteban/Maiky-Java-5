import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe un numero: ");
        int n = sc.nextInt();

        if (n < 0) {
            n = n * -1; 
        }

        int digitos = 0;

        while (n > 0) {
            n = n / 10;
            digitos++;
        }

        System.out.println("El numero tiene " + digitos + " dígitos");

        sc.close();
    }
}
