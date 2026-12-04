package UD5A.B;

import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        int suma = 0;
        for (int i = 1; i <= 5; i++) {
            suma += i * i;
        }
        System.out.println("La suma de los cuadrados es " + suma);
    }
}
