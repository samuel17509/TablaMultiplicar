import java.util.Scanner;

public class TablaMultiplicar {
    public static void main (String[] args) {
        Scanner Tabla = new Scanner(System.in);

        System.out.print("Elegie una tabla de multiplicar del 1 al 10: ");

        int numero = Tabla.nextInt();

        for(int i = 1; i <= 10; i++) {
            System.out.println(numero + "X" + i + "=" + (numero*i));

        }
        Tabla.close();
    }
}