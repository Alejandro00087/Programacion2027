package UD5A.B;

import java.util.Scanner;

public class EJ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿En qué año naciste? ");
        int nacimiento = sc.nextInt();
        int edad = java.time.Year.now().getValue() - nacimiento;
        for (int i = 1; i <= edad; i++) {
            System.out.println("Has cumplido " + i + " años");
        }
    }
}
