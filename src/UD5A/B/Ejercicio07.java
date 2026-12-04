package UD5A.B;

import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(java.util.Locale.US);
        System.out.print("¿Cuántas notas vas a introducir? ");
        int n = sc.nextInt();
        while (n <= 0) {
            System.out.print("Introduce una cantidad positiva: ");
            n = sc.nextInt();
        }
        double suma = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Dime número " + i + ": ");
            suma += sc.nextDouble();
        }
        System.out.println("La media de todas las notas es " + suma / n);
    }
}
