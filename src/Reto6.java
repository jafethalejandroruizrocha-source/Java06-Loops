public class Reto6 {
    public static void main(String[] args) {
        int n = 12, a = 0, b = 1;
        System.out.print("Secuencia: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }
    }
}