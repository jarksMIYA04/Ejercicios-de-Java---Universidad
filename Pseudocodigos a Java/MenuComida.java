import java.util.Scanner;

public class MenuComida {

    public static void main(String[] args) {
        Scanner lutchia = new Scanner(System.in);
        // Definición de variabless
        int opcioncini;
        int eleccion;
        int cantidad;
        double totalPagar;

        do {

            System.out.println("");
            System.out.println("Menu de Comida"); //Nombre del programita

            System.out.println("1-- Combo 1 (10 Alitas de Pollo Frito, 1L Gaseosa) C$300.");
            System.out.println("2-- Precios Individuales 1L Gaseosa: C$75, 10 Alitas de Pollo Frito C$275.");
            System.out.println("3-- Combo 2 (1L Cacao, Hot Dog) C$280.");
            System.out.println("4-- Precios Individuales 1L Cacao: C$225, Hot Dog: C$100.");
            System.out.println("5-- Salir del menú.");
            System.out.println("");
            System.out.println("Ingrese una opción del Menú mostrado: ");
            opcioncini = lutchia.nextInt();

            if (opcioncini > 0 && opcioncini <= 5) {
                switch (opcioncini) {
                    case 1:
                        System.out.println("Combo 1");
                        System.out.println("Ingrese la cantidad a comprar: ");
                        cantidad = lutchia.nextInt();
                        totalPagar = 300 * cantidad;
                        System.out.println("Total a pagar es C$" + totalPagar);
                        break;
                    case 2:
                        System.out.println("Precios individuales");
                        System.out.println("1-- 1L Gaseosa: C$75");
                        System.out.println("2-- 10 Alitas de Pollo Frito: C$275");
                        System.out.println("Ingrese una opción del menú mostrada: ");
                        eleccion = lutchia.nextInt();
                        if (eleccion > 0 && eleccion <= 2) {
                            switch (eleccion) {
                                case 1:
                                    System.out.println("1L Gaseosa");
                                    System.out.println("Ingrese la cantidad a comprar: ");
                                    cantidad = lutchia.nextInt();
                                    totalPagar = 75 * cantidad;
                                    System.out.println("Total a pagar es C$" + totalPagar);
                                    break;
                                case 2:
                                    System.out.println("10 Alitas de Pollo Frito");
                                    System.out.println("Ingrese la cantidad a comprar: ");
                                    cantidad = lutchia.nextInt();
                                    totalPagar = 275 * cantidad;
                                    System.out.println("Total a pagar es C$" + totalPagar);
                                    break;
                            }
                        } else {
                            System.out.println("El numero ingresado no corresponde a ninguna de las opciones");
                        }
                        break;
                    case 3:
                        System.out.println("Combo 2");
                        System.out.print("Ingrese la cantidad a comprar: ");
                        cantidad = lutchia.nextInt();
                        totalPagar = 280 * cantidad;
                        System.out.println("Total a pagar es C$" + totalPagar);
                        break;
                    case 4:

                        System.out.println("Precios individuales");
                        System.out.println("1-- 1L Cacao: C$225");
                        System.out.println("2-- Hot Dog: C$100");
                        System.out.println("Ingrese una opción del menú mostrada: ");
                        eleccion = lutchia.nextInt();
                        if (eleccion > 0 && eleccion <= 2) {
                            switch (eleccion) {
                                case 1:
                                    System.out.println("1L Cacao");
                                    System.out.println("Ingrese la cantidad a comprar: ");
                                    cantidad = lutchia.nextInt();
                                    totalPagar = 225 * cantidad;
                                    System.out.println("Total a pagar es C$" + totalPagar);
                                    break;
                                case 2:
                                    System.out.println("Hot Dog");
                                    System.out.println("Ingrese la cantidad a comprar: ");
                                    cantidad = lutchia.nextInt();
                                    totalPagar = 100 * cantidad;
                                    System.out.println("Total a pagar es C$" + totalPagar);
                                    break;
                            }
                        } else {
                            System.out.println("El numero ingresado no corresponde a ninguna de las opciones");
                        }
                        break;
                    case 5:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("El numero ingresado no corresponde a ninguna de las opciones");
                        break;
                }
            } else {
                System.out.println("El numero ingresado no corresponde a ninguna de las opciones");
            }
        } while (opcioncini != 5);
        lutchia.close();
    }
}
