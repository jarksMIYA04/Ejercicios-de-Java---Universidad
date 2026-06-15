import java.util.Scanner;
public class RegistroPacientes {

    public static void main(String [] args){

        int i, cantidad; //definicion de variabless

        Scanner lutchia = new Scanner(System.in);
        
        System.out.println("");
        System.out.println("Registro de Pacientes 64!"); //Nombre del programita
        System.out.println("Escriba la cantidad de pacientes que desee guardar en el registro: ");
        cantidad = lutchia.nextInt();

        String pacientes[] = new String [cantidad]; //dimensionar el vector de pacientes con la cantidad ingresada por el usuario

        for (i = 0; i < cantidad; i++) {
            System.out.println("Ingrese el nombre del paciente " + (i+1) + ": ");
            pacientes[i] = lutchia.next();
        }

        System.out.println("");
        System.out.println("Lista de Pacientes");
        for (i = 0; i < cantidad; i++) {
            System.out.println("Paciente " + (i+1) + ": " + pacientes[i]);
        }

        lutchia.close();

    }

}
