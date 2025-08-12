package sequencial;
import java.util.Scanner;

public class Doze {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua altura (cm): ");
        double alt = scanner.nextDouble()/100;

        double pesoidealH = (alt*72.7) - 58;
        double pesoidealM = (alt*62.1) - 44.7;
        System.out.println("Peso ideal (Homem): "+ (float)pesoidealH + "kg");
        System.out.println("Peso ideal (Mulher): "+ (float)pesoidealM + "kg");
    }
}