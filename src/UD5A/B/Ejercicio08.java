package UD5A.B;

import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce N1: ");
        int a = sc.nextInt();
        System.out.print("Introduce N2: ");
        int b = sc.nextInt();
        while (b <= a) {
            System.out.print("N2 debe ser mayor que N1, vuelve a introducirlo: ");
            b = sc.nextInt();
        }
        int pares = 0;
        for (int i = a; i <= b; i++) {
            System.out.print(i);
            if (i < b) System.out.print(" - ");
            if (i % 2 == 0) pares++;
        }
        System.out.println("\nLa cantidad de pares es: " + pares);
    }
}
