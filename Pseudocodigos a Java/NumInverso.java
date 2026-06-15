import java.util.Scanner;
public class NumInverso {
    public static void main(String [] args) {
        //definicion de variables
        int num, resto, inverso;

        //inicializacion de la variable del inverso
        inverso = 0;

        Scanner lutchia = new Scanner(System.in);

        System.out.println("");
        System.out.println("¡Descubre el  inverso de un número!");
        System.out.println("Ingrese el número que desea invertir:");
        num = lutchia.nextInt();
        while (num > 0){
            resto = num % 10;
            inverso = inverso * 10 + resto;
            num/=10;
        }

        System.out.println("El inverso del numero es: " + inverso);

        lutchia.close();

    }
}
