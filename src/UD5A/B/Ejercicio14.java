package UD5A.B;

import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la altura de la pirámide: ");
        int altura = sc.nextInt();
        System.out.print("Introduce el carácter de relleno: ");
        char relleno = sc.next().charAt(0);
        for (int i = 1; i <= altura; i++) {
            for (int j = 0; j < altura - i; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1 || i == altura) System.out.print(relleno);
                else System.out.print(" ");
            }
            System.out.println();
        }
    }
}
