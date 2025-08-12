package sequencial;
import java.util.Scanner;
public class Seis {
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("Digite o raio do círculo: ");
	int raio;
	raio = scanner.nextInt();
	System.out.println("A área é: "+3.1415*(raio*raio));
	}
}
