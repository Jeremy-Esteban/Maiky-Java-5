import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribe una frase: ");
        String frase = sc.nextLine();

        int palabras = 0;
        int letras = 0;
        int espacios = 0;

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);

            if (c == ' ') {
                espacios++;
            } else {
                letras++;
            }
        }

        if (frase.length() > 0) {
            palabras = 1; 
            for (int i = 0; i < frase.length(); i++) {
                if (frase.charAt(i) == ' ') {
                    palabras++;
                }
            }
        }

        System.out.println("Palabras: " + palabras);
        System.out.println("Letras: " + letras);
        System.out.println("Espacios: " + espacios);

        sc.close();
    }
}
