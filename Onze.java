package sequencial;
import java.util.Scanner;

public class Onze {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua altura (cm): ");
        double alt = scanner.nextDouble()/100;

        double pesoideal = (alt*72.7) - 58;
        System.out.println("Peso ideal: "+ (float)pesoideal + "kg");
    }
}