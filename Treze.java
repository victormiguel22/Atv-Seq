package sequencial;
import java.util.Scanner;

public class Treze {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o peso dos peixes (kg): ");
        double peso = scanner.nextDouble();

        double excesso = peso - 50;
        double multa;

        if (excesso > 0) {
            multa = excesso * 4.0;
        } else {
            excesso = 0;
            multa = 0;
        }

        System.out.println("Excesso: " + excesso + " kg");
        System.out.println("Multa: R$ " + multa);

    }
}