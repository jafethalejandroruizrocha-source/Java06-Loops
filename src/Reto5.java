import java.util.Scanner;

public class Reto5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n1. Saldo\n2. Ingresar\n3. Retirar\n4. Movimientos\n5. Divisas\n0. Salir");
            opcion = sc.nextInt();

            if (opcion == 5) {
                System.out.println("Seleccionó: Convertir divisas (MXN, USD, EUR)");
            } else if (opcion != 0) {
                System.out.println("Seleccionó la opción: " + opcion);
            }
        } while (opcion != 0);
    }
}
