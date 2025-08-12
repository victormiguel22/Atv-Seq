package sequencial;
import java.util.Scanner;

public class Dez {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int num2 = scanner.nextInt();

        System.out.print("Digite um número real: ");
        double num3 = scanner.nextDouble();

        double resultado1 = (2 * num1) * (num2 / 2);

        double resultado2 = (3 * num1) + num3;

        double resultado3 = num3*num3*num3;

        System.out.println("a) Produto do dobro do primeiro com metade do segundo: " + resultado1);
        System.out.println("b) Soma do triplo do primeiro com o terceiro: " + resultado2);
        System.out.println("c) Terceiro número elevado ao cubo: " + resultado3);

    }
}