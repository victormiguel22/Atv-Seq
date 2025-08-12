package sequencial;
import java.util.Scanner;
public class Cinco {
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("Digite uma medida em metros: ");
	int metros;
	metros = scanner.nextInt();
	System.out.println(metros+ " em centímetros = "+metros/100);
	}
}
