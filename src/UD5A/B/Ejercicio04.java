package UD5A.B;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        int n = sc.nextInt();
        if (n >= 0) {
            for (int i = 0; i < n; i++) System.out.print("*");
        } else {
            for (int i = 0; i > n; i--) System.out.print("#");
        }
    }
}
