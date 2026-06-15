public class OperacionesCondicionales {
 //Operaciones condicionales: && (Y) y || (O)
    public static void main(String[] args){

        int a = 10, b = 20, c = 30; 
        
        System.out.println("¿a es mayor que b y b es menor que c, chat? " + (a > b&& b < c));
        System.out.println("¿a es mayor que b o b es menor que c, chat? " + (a > b || b < c));
        
    }

}
