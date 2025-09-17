import java.util.Random;

public class Ejercicio9 {
    public static void main(String[] args) {
        Random rand = new Random();

        String letras = "abcde12345"; 
        String password = "";

        for (int i = 0; i < 8; i++) {
            int pos = rand.nextInt(letras.length());
            password = password + letras.charAt(pos); 
        }

        System.out.println("Tu contraseña es: " + password);
    }
}
