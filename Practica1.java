import java.util.Scanner;

public class Practica1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[15];
        double sumaImpares = 0;
        int contImpares = 0;
        int contNegativos = 0;

        // pedir 15 numeros
        System.out.println("Ingresa 15 numeros enteros:");
        for (int i = 0; i < 15; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("\n--- Resultados ---");

        // a) raiz cuadrada de pares positivos
        System.out.println("Raices cuadradas de pares positivos:");
        for (int n : numeros) {
            if (n > 0 && n % 2 == 0) {
                System.out.println("√" + n + " = " + Math.sqrt(n));
            }
        }

        // b) contar negativos
        for (int n : numeros) {
            if (n < 0) {
                contNegativos++;
            }
        }
        System.out.println("Total de numeros negativos: " + contNegativos);

        // c) promedio de impares
        for (int n : numeros) {
            if (n % 2 != 0) {
                sumaImpares += n;
                contImpares++;
            }
        }

        if (contImpares > 0) {
            double promedio = sumaImpares / contImpares;
            System.out.println("Promedio de impares: " + promedio);
        } else {
            System.out.println("No se ingresaron numeros impares.");
        }

        sc.close();
    }
}
