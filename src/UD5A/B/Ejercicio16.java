package UD5A.B;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d1, d2, h1, h2;
        do {
            System.out.print("Introduce primer día (1-7): ");
            d1 = sc.nextInt();
            while (d1 < 1 || d1 > 7) {
                System.out.print("Introduce un día válido (1-7): ");
                d1 = sc.nextInt();
            }
            System.out.print("Introduce la hora del primer día: ");
            h1 = sc.nextInt();
            while (h1 < 0 || h1 > 23) {
                System.out.print("Introduce una hora válida: ");
                h1 = sc.nextInt();
            }
            System.out.print("Introduce segundo día (1-7): ");
            d2 = sc.nextInt();
            while (d2 < 1 || d2 > 7) {
                System.out.print("Introduce un día válido (1-7): ");
                d2 = sc.nextInt();
            }
            if (d2 <= d1 && !(d1 == 7 && d2 == 7)) {
                System.out.println("El segundo día debe ser posterior al primero.");
            }
        } while (d2 <= d1 && !(d1 == 7 && d2 == 7));
        System.out.print("Introduce la hora del segundo día: ");
        h2 = sc.nextInt();
        while (h2 < 0 || h2 > 23 || (d1 == 7 && h2 < h1)) {
            if (d1 == 7 && h2 < h1) System.out.println("Es domingo y la primera hora es mayor que la segunda");
            System.out.print("Introduce una hora válida: ");
            h2 = sc.nextInt();
        }
        int horas = (d2 - d1) * 24 + h2 - h1;
        System.out.println("Horas transcurridas: " + horas);
    }
}
