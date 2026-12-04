package UD5A.B;

import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0, validos = 0, fallos = 0, anterior = 0;
        System.out.print("Número 1: ");
        int n = sc.nextInt();
        while (n != 0) {
            total++;
            if (total == 1 || n > anterior) {
                validos++;
            } else {
                fallos++;
                System.out.println("Fallo! Errores = " + fallos);
            }
            anterior = n;
            System.out.print("Número " + (validos + 1) + ": ");
            n = sc.nextInt();
        }
        System.out.println("----------------------------------");
        System.out.println("Total de números introducidos: " + total);
        System.out.println("Total de números válidos: " + validos);
        System.out.println("Total de fallos: " + fallos);
    }
}
