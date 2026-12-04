package UD4;

import java.util.Scanner;
import java.text.DecimalFormat; // 1. Importamos la clase DecimalFormat para dar formato a los números

public class makeitreal2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // 2. Solicitamos el precio del producto al usuario
        System.out.print("Introduce el precio del producto: ");
        double baseImponible = entrada.nextDouble();

        // 3. Realizamos los cálculos del IVA (21%) y el precio final
        double iva = baseImponible * 0.21;
        double precioFinal = baseImponible + iva;

        // 4. Creamos el objeto DecimalFormat con el patrón que pide el enunciado ("#,##0.00")
        // Este patrón añade separadores de miles y fuerza siempre 2 decimales
        DecimalFormat formato = new DecimalFormat("#,##0.00");

        // 5. Mostramos los resultados utilizando printf y el método .format() de DecimalFormat
        // Como DecimalFormat devuelve un String ya formateado, usamos el especificador %s
        System.out.printf("Base imponible: %s €\n", formato.format(baseImponible));
        System.out.printf("IVA (21%):      %s €\n", formato.format(iva));
        System.out.printf("Precio final:   %s €\n", formato.format(precioFinal));

        entrada.close();
    }
}