import java.util.Scanner;

public class CalcIVA{
    public static void main(String[] args){
    Scanner Scanner = new Scanner(System.in);
    
    final double IVA = 1.16;
    double res1;
    double res2;
    double res3;
    double resf;

        System.out.println("Buen día");
        System.out.println("Vamos a calcular el costo final de tus tres productos");
        System.out.println("Ingresa el costo del primer producto");
        double prod1 = Scanner.nextDouble();
        System.out.println("Ingresa el costo del segundo producto");
        double prod2 = Scanner.nextDouble();
        System.out.println("Ingresa el costo del tercer producto");
        double prod3 = Scanner.nextDouble();
    
        res1 = prod1 * IVA;
        res2 = prod2 * IVA;
        res3 = prod3 * IVA;
        resf = res1 + res2 + res3;

        System.out.println("El costo final de tus productos es: ");
        System.out.println("$" + res1);
        System.out.println("$" + res2);
        System.out.println("$" + res3);
        System.out.println("Tu total es de $" + resf);
        System.out.println("Gracias por usar este sistema");

}

}