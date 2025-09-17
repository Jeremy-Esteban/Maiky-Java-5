import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe un número: ");
        String num = sc.nextLine();
        String invertido = "";
        for (int i = num.length() - 1; i >= 0; i--) {
            invertido = invertido + num.charAt(i);
        }

        if (num.equals(invertido)) {
            System.out.println("Es capicua");
        } else {
            System.out.println("No es capicua");
        }

        sc.close();
    }
}
