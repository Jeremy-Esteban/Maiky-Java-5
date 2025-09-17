import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe el numero positivo: ");
        int n = sc.nextInt();

        int[] bin = new int[100]; 
        int i = 0;

        while (n > 0) {
            bin[i] = n % 2;
            n = n / 2;
            i++;
        }

        System.out.print("En binario es: ");
        for (int j = i - 1; j >= 0; j--) {
            System.out.print(bin[j]);
        }

        sc.close();
    }
}
