package sequencial;
import java.util.Scanner;
public class Quatro {
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("Digite o a primeira nota");
	int numero1, numero2, numero3, numero4;
	numero1 = scanner.nextInt();
	System.out.println("Digite a segunda nota");
	numero2 = scanner.nextInt();
	System.out.println("Digite a terceira nota");
	numero3 = scanner.nextInt();
	System.out.println("Digite a quarta nota");
	numero4 = scanner.nextInt();
	System.out.println("A média é: "+(numero1+numero2+numero3+numero4)/4);
	}
}
