import java.util.Scanner;

public class CalculoRadio{
    public static void main(String[] args){
        Scanner Scanner = new Scanner(System.in);

        double areacir; 
        double PI = 3.1416;
        System.out.println("Introduce el radio del ciruculo:");
        double radio = Scanner.nextDouble();

        areacir = PI * (radio*radio);

        System.out.println("El area de tu circulo es " + areacir);
    }
    
}
