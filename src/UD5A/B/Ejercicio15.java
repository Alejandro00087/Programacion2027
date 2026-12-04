package UD5A.B;

import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una hora en formato (HH:MM:SS): ");
        String hora = sc.next();
        while (!hora.matches("([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]")) {
            System.out.print("Formato incorrecto, vuelve a introducirla: ");
            hora = sc.next();
        }
        int h = Integer.parseInt(hora.substring(0, 2));
        int m = Integer.parseInt(hora.substring(3, 5));
        int s = Integer.parseInt(hora.substring(6, 8));
        while (true) {
            Thread.sleep(1000);
            s++;
            if (s == 60) { s = 0; m++; }
            if (m == 60) { m = 0; h++; }
            if (h == 24) h = 0;
            System.out.printf("%02d:%02d:%02d%n", h, m, s);
        }
    }
}
