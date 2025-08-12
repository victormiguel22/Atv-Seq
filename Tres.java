package sequencial;
import java.util.Scanner;
public class Tres {
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("Digite o primeiro número");
	int numero1, numero2;
	numero1 = scanner.nextInt();
	System.out.println("Digite o segundo número");
	numero2 = scanner.nextInt();
	System.out.println("A soma é: "+(numero1 + numero2));
	}
}
