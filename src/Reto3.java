import java.util.Scanner;
import java.util.Random;

public class Reto3 {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int numeroAzar = rand.nextInt(10) + 1;
        int intento = 0;

        while (intento != numeroAzar) {
            System.out.print("Adivina el número (1-10): ");
            intento = sc.nextInt();

            if (intento < numeroAzar) {
                System.out.println("El número es mayor.");
            } else if (intento > numeroAzar) {
                System.out.println("El número es menor.");
            }
        }
        System.out.println("¡Felicidades! Adivinaste.");
    }
}
