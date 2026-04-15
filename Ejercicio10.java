public class Ejercicio10 {
    public static int multiplicacion(int a, int b) {
        if (b == 0) return 0;
        return a + multiplicacion(a, b - 1);
    }

    public static void main(String[] args) {
        System.out.println(multiplicacion(3, 4));
    }
}