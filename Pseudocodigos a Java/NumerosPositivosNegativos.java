import java.util.Scanner;

public class NumerosPositivosNegativos {

    public static void main(String[] args) {

        double num; // definicion de variables

        Scanner lutchia = new Scanner(System.in);

        System.out.println("");
        System.out.println("¡Descubre si un numero es Positivo o Negativo!"); // Nombre del programm
        System.out.println("Ingrese un número:");
        num = lutchia.nextDouble();

        if (num > 0) { // positivo
            System.out.println("El número ingresado es positivo.");
        }

        else if (num == 0) { // nulo
            System.out.println("El número ingresado es nulo.");
        }

        else { // negativo
            System.out.println("El número ingresado es negativo.");
        }

        lutchia.close();

    }

}
