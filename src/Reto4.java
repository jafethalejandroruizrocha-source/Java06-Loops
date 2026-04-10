import java.util.Scanner;

public class Reto4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        System.out.print("Ingresos mensuales: ");
        double ingresos = sc.nextDouble();

        double primaBase;
        if (edad > 70) primaBase = 500;
        else if (edad >= 50) primaBase = 400;
        else if (edad >= 30) primaBase = 250;
        else primaBase = 100;

        double aumento = (ingresos >= 300) ? 0.10 : 0.05;
        double primaFinal = primaBase * (1 + aumento);

        System.out.println("La prima mensual es: $" + primaFinal);
    }
}
