public class Main {

    public static int pot(int a, int b) {
        if (b == 0) {
            return 1;
        }
        return a * pot(a, b - 1);
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 0;
        int resultado = pot(a, b);
        System.out.println(a + " ^ " + b + " = " + resultado);
    }
}
