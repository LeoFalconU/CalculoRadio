import java.util.Scanner;

public class CalculoRadio{
    public static void main(String[] args){
        Scanner Scanner = new Scanner(System.in);

        double areacir; 
        double PI = 3.1416;
        System.out.println("Vamos a calcular el area de un Círculo");
        System.out.println("Introduce el radio del círuculo:");
        double radio = Scanner.nextDouble();

        areacir = PI * (radio*radio);

        System.out.println("El area de tu círculo es " + areacir);
        System.out.println("Pasa un buen día");
    }
    
}
