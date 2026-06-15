import java.util.Scanner;
public class RangoSueldo {

    public static void main(String [] args) {

        int sueldo; //definicion de variables

        Scanner lutchia = new Scanner(System.in);
        
        System.out.println("");
        System.out.println("¿En que rango se encuentra tu sueldo?"); //Nombre del programita
        System.out.println("Ingrese su sueldo: ");
        sueldo = lutchia.nextInt();

        if (sueldo < 300 ) { //Si el sueldo es menor a 300
            System.out.println("Vaya, su sueldo está en el rango minimo...");
        }
            else if (sueldo <= 600) { //Si el sueldo está entre 300 y 600
                System.out.println("Vaya, su sueldo está en el rango medio, ¡nada mal!");
            }

                else { //Si el sueldo es mayor a 600
                   System.out.println("Vaya, ¡su sueldo es alto! Que grande B)");
                   }

        lutchia.close();


    }
}
