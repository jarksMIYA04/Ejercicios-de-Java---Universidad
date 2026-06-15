import java.util.Scanner;
public class ClasificacionEdad {

    public static void main(String [] args){

        int edad; //Definicion de varible para almacenar la edad del usuario

        Scanner lutchia = new Scanner(System.in);
        
        System.out.println("");
        System.out.println("¿Adulto, adolescente o niño? ¡Descubrelo!"); //Nombre del programa juejue
        System.out.println("Ingrese su edad:");
        edad = lutchia.nextInt();

        if (edad <= 12) { //Si el usuario es un niño
            System.out.println("Amiguito, la vida apenas esta comenzando para ti... ¡eres un niño!");
        }
            else if (edad <= 17) { //Si el usuario es un adolescente
                System.out.println("Vaya.. ¡eres un adolescente! ¿Como van esas crisis existenciales amigo?");
            }

                else { //Si el usuario es un adulto troste
                   System.out.println("Uff la edad ya te esta pesando... ¡eres un adulto!");
                   }

        lutchia.close();


    }
}
