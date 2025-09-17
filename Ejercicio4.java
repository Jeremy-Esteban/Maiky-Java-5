import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        System.out.println("Ingresa los 9 numeros para la matriz 3x3:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                while (!sc.hasNextInt()) {
                    sc.next(); 
                    System.out.print("Por favor escribe un numero entero para [" + i + "][" + j + "]: ");
                }
                matriz[i][j] = sc.nextInt();
            }
        }

        int sumaPrincipal = matriz[0][0] + matriz[1][1] + matriz[2][2];
        int sumaSecundaria = matriz[0][2] + matriz[1][1] + matriz[2][0];

        System.out.println("Suma diagonal principal: " + sumaPrincipal);
        System.out.println("Suma diagonal secundaria: " + sumaSecundaria);

        sc.close();
    }
}
