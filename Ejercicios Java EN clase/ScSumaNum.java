import java.util.Scanner; //Scanner es una clase perteneciente al paquete util, que se utiliza para capturar información del usuario a través de la consola.
public class ScSumaNum{

    public static void main(String [] args){

        int x, y;

        Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese el primer número: ");
            x = sc.nextInt(); //Metodo para capturar información del usuario
            System.out.println("Ingrese el segundo número: ");
            y = sc.nextInt(); //Metodo para capturar información del usuario

        System.out.println("La suma es: " + (x + y));

        sc.close(); //Cierra el objeto Scanner para liberar recursos.
    }
}
//Los parentesis indican que es un metodo, el punto indica que es un método perteneciente a la clase Scanner, el nombre del método es nextInt y se utiliza para capturar un número entero ingresado por el usuario a través de la consola.