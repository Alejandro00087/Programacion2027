package UD5A.B;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine();
        System.out.print("Introduce una letra: ");
        char letra = sc.next().charAt(0);
        int contador = 0;
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == letra) contador++;
        }
        System.out.println("La letra '" + letra + "' aparece " + contador + " veces en la frase '" + frase + "'");
    }
}
