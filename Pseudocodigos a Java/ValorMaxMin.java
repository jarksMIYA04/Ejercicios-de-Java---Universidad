import java.util.Scanner;

public class ValorMaxMin {
    public static void main(String[] args) {

        int valor, max, min, i; // definicion de variables
        Scanner lutchia = new Scanner(System.in);

        // se inicializan las variables
        min = 0;
        max = 0;

        System.out.println("¡Descubre el valor maximo y minimo de una serie de 100 números!"); // Nombre del programa
                                                                                               // kkk

        System.out.println("");
        for (i = 1; i <= 100; i++) {
            // escribir "i++" es lo mismo que "i = i + 1. Además tambien puede escribirse
            // "i+=1"
            System.out.print("Ingrese el valor " + i + ": ");
            valor = lutchia.nextInt();

            if (valor > max) {
                max = valor;
            }

            if (valor < min) {
                min = valor;
            }
        }

        // Los resultadosss
        System.out.println("El valor máximo encontrado en la serie de 100 números es: " + max);
        System.out.println("El valor mínimo encontrado en la serie de 100 números es: " + min);

        lutchia.close();
    }

}
