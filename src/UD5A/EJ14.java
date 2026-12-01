package UD5A;

import java.util.Scanner;

public class EJ14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int euros, billetes;

        System.out.println("Introduce una cantidad de euros (multiplo de 5):");
        euros = sc.nextInt();

        billetes = euros / 500;
        if (billetes > 0) {
            System.out.println(billetes + " billete(s) de 500 euros");
        }
        euros = euros % 500;

        billetes = euros / 200;
        if (billetes > 0) {
            System.out.println(billetes + " billete(s) de 200 euros");
        }
        euros = euros % 200;

        billetes = euros / 100;
        if (billetes > 0) {
            System.out.println(billetes + " billete(s) de 100 euros");
        }
        euros = euros % 100;

        billetes = euros / 50;
        if (billetes > 0) {
            System.out.println(billetes + " billete(s) de 50 euros");
        }
        euros = euros % 50;

        billetes = euros / 20;
        if (billetes > 0) {
            System.out.println(billetes + " billete(s) de 20 euros");
        }
        euros = euros % 20;

        billetes = euros / 10;
        if (billetes > 0) {
            System.out.println(billetes + " billete(s) de 10 euros");
        }
        euros = euros % 10;

        billetes = euros / 5;
        if (billetes > 0) {
            System.out.println(billetes + " billete(s) de 5 euros");
        }

    }
}
