package sequencial;
	import java.util.Scanner;
public class Sete {
	
		public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o lado do quadrado (cm): ");
		int lado;
		lado = scanner.nextInt();
		System.out.println("A área é: "+lado*lado + "cm");
		}
	}
