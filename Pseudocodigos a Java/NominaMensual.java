import java.util.Scanner;
public class NominaMensual {

    public static void main(String[] args){

        String nombreempleado;
        Double HorasTrabajadas, PrecioHora, HorasExtra, Impuesto, SalarioBruto, SalarioNeto;

        Scanner lutchia = new Scanner(System.in);

        System.out.println("Ingrese nombre de empleado: ");
        nombreempleado = lutchia.nextLine();
        System.out.println("Ingrese horas trabajadas: ");
        HorasTrabajadas = lutchia.nextDouble();
        System.out.println("Ingrese el precio por hora trabajadas: ");
        PrecioHora = lutchia.nextDouble();


        if (HorasTrabajadas <= 35) {
            SalarioBruto = HorasTrabajadas * PrecioHora;
        } 
        
        else {
            HorasExtra = (HorasTrabajadas - 35) * 1.5;
            SalarioBruto = (35 + HorasExtra) * PrecioHora;
        }

        if (SalarioBruto <= 2000) {
            Impuesto = 0.0;
        } else if (SalarioBruto <= 2220) {
            Impuesto = (SalarioBruto - 2000) * 0.20;
        } else {
            Impuesto = (220 * 0.20) + (SalarioBruto - 2220) * 0.30;
        }

        SalarioNeto = SalarioBruto - Impuesto;

        System.out.println("Usted es: " + nombreempleado);
        System.out.println("Su salario bruto es de: " + SalarioBruto);
        System.out.println("Su impuesto es de: " + Impuesto);
        System.out.println("Su salario neto es: " + SalarioNeto);
        
        lutchia.close();


    }
    
}
