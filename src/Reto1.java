import java.util.Scanner;
import java.util.Random;

public class Reto1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Ingrese el número total de participantes: ");
        int totalParticipantes = sc.nextInt();

        int ganador = rand.nextInt(totalParticipantes) + 1;

        System.out.println("El número ganador es: " + ganador);
    }
}
