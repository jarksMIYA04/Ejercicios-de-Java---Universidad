import java.util.Scanner;
public class ClasificacionCalificaciones {

    public static void main(String [] args) {

        int nota; //Definicion de variable para almacenar la nota del estudiante

        Scanner lutchia = new Scanner(System.in);

        System.out.println("Comprobador del estado de nota de un estudiante."); //Nombre del programa
        System.out.println("Ingrese la nota del estudiante:"); 
        nota = lutchia.nextInt();

        if (nota<60) { //Si el estudiante esta reprobado

            System.out.println("El estudiante esta reprobado.");
            
        }

        else if (nota<=69) { //Si el estudiante va a recuperacion
            System.out.println("El estudiante va a recuperacion.");
        }

        else { //Si el estudiante esta aprobado
            System.out.println("El estudiante esta aprobado.");
        }

        lutchia.close();

    }
}
