import java.util.Scanner;
public class CalificacionesVector {
    public static void main(String[] args) {

        int notas[] = new int[6], i;

        Scanner lutchia = new Scanner(System.in);

        for (i = 0;i < 6;i++) {
            do{
            System.out.println("Ingrese la calificación " + (i+1) + ": ");
            notas[i] = lutchia.nextInt();

            if (notas[i] < 0 || notas[i] > 100) {
                System.out.println("Error, la calificación ingresada no es válida. Ingrese una calificación entre 0 y 100");
            }
        }while (notas[i]<0 || notas[i] > 100); 
        }

        lutchia.close();

        for (i = 0; i < 6; i++) {

            System.out.println("La calificación " + (i + 1) + " es: " + notas[i]);
    }
    
}



}
