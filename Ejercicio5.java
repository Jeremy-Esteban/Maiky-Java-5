import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribe el numero de filas: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int valor = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(valor + " ");
                valor = valor * (i - j) / (j + 1);
            }

            System.out.println();
        }

        sc.close();
    }
}
