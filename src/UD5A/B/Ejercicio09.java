package UD5A.B;

import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        int n = sc.nextInt();
        boolean primo = n >= 2;
        for (int i = 2; i <= n / i && primo; i++) {
            if (n % i == 0) primo = false;
        }
        if (primo) System.out.println(n + " es primo");
        else System.out.println(n + " no es primo");
    }
}
