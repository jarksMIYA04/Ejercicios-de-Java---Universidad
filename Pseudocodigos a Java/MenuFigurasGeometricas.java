import java.util.Scanner;

public class MenuFigurasGeometricas {
    public static void main(String[] args) {

        // Definicion de variables
        int figurita; // Servirá para elegir la figura geometrica a calcular el areaa
        float base, lado, altura, area; // Almacenará las medidas de las figuras gemotricas y el resultado del areaaa B)

        Scanner lutchia = new Scanner(System.in);

        do {
            System.out.println("");
            System.out.println("Calculadora de Areas de Figuras Geometricas 64"); // Nombre del programa jeje
            System.out.println("");
            System.out.println("Elija una de las figuras geometricas");
            System.out.println("1-- Cuadrado");
            System.out.println("2-- Triangulo");
            System.out.println("3-- Rectangulo");
            System.out.println("4-- Salir del programa");
            System.out.println("");
            System.out.println("Ingrese una de las opciones: ");
            figurita = lutchia.nextInt();
            System.out.println("");

            if (figurita > 0 && figurita <= 4) { // Si el número ingresado corresponde con una de las opciones de la interfaz del programa seguirá tranquilo, sino, se mostrará un mensaje de error

                switch (figurita) { // Switch para ejecutar el bloque de codigo según la figura elegida yesyes
                    case 1:
                        System.out.println("Cuadrado");
                        System.out.println("Ingrese la medida de los lados del cuadrado");
                        lado = lutchia.nextFloat();
                        area = lado * lado;
                        System.out.println("El area del cuadrado es de: " + area + " cm²");
                        break;
                    case 2:
                        System.out.println("Triangulo");
                        System.out.println("Ingrese la medida de la base del triangulo");
                        base = lutchia.nextFloat();
                        System.out.println("Ingrese la medida de la altura del triangulo");
                        altura = lutchia.nextFloat();
                        area = (base * altura) / 2;
                        System.out.println("El area del triangulo es de: " + area + " cm²");
                        break;
                    case 3:
                        System.out.println("Rectangulo");
                        System.out.println("Ingrese la medida de la base del rectangulo");
                        base = lutchia.nextFloat();
                        System.out.println("Ingrese la medida de la altura del rectangulo");
                        altura = lutchia.nextFloat();
                        area = base * altura;
                        System.out.println("El area del rectangulo es de: " + area + " cm²");
                        break;
                    case 4:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Error, el número ingresado no corresponde a ninguna de las opciones de la interfaz. Intente nuevamente");
                        break;

                }
            }

            else {

                System.out.println("Error, el numero no corresponde con ninguna de las opciones");
            }
        } while (figurita != 4);

        lutchia.close();

    }
}