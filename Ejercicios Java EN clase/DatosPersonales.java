import java.util.Scanner;
public class DatosPersonales {

      public static void main(String[] args) {

        String nombres, apellidos, direccion;
        int edad;
        char sexo;

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese sus nombres: ");
        nombres = sc.nextLine();
        System.out.println("Ingrese sus apellidos: ");
        apellidos = sc.nextLine();
        System.out.println("Ingrese su edad: ");
        edad = sc.nextInt();
        System.out.println("Ingrese su sexo. Si es masculino, escriba 'M'; si es femenino, escriba 'F': ");
        sexo = sc.next().charAt(0);
         sc.nextLine(); // Consumir el salto de línea pendiente después de nextInt()
        System.out.println("Ingrese su dirección: ");
        direccion = sc.nextLine();

        System.out.println("Sus datos personales son:");
        System.out.println("Nombres: " + nombres);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Edad: " + edad);
        System.out.println("Sexo: " + sexo);
        System.out.println("Dirección: " + direccion);
        sc.close();
      }

}
