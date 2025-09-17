import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribe un numero: ");
        int n = sc.nextInt();

        int suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                suma = suma + i; 
            }
        }
        if (suma == n) {
            System.out.println(n + " es un numero perfecto");
        } else {
            System.out.println(n + " no es un numero perfecto");
        }

        sc.close();
    }
}
