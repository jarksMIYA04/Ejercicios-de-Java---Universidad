import java.util.Scanner;
public class MenuDiaSemana {

    public static void main(String[] args) {

        int numdia;

        Scanner lutchia = new Scanner (System.in);

        do {
        System.out.println("");
        System.out.println("--Días de la Semana--");
        System.out.println("1-- Lunes");
        System.out.println("2-- Martes");
        System.out.println("3-- Miércoles");
        System.out.println("4-- Jueves");
        System.out.println("5-- Viernes");
        System.out.println("6-- Sábado");
        System.out.println("7-- Domingo");
        System.out.println("8-- Salir del Programa");

        System.out.println("Ingrese un día de la semana por medio de uno de los números mostrados en la interfaz o ingrese el número 8 para Salir del programa");
        numdia = lutchia.nextInt();

        switch (numdia) {
            case 1: System.out.println("Lunes");
            break;
            case 2: System.out.println("Martes");
            break;
            case 3: System.out.println("Miércoles");
            break;
            case 4: System.out.println("Jueves");
            break;
            case 5: System.out.println("Viernes");
            break;
            case 6: System.out.println("Sábado");
            break;
            case 7: System.out.println("Domingo");
            break;
            case 8: System.out.println("Saliendo del programa...");
            break;
            default: System.out.println("Error, el número ingresado no corresponde a ninguna de las opciones de la interfaz. Ingrese un número valido");
            break;
        }

    } while(numdia != 8);

        lutchia.close();
    }
    
}