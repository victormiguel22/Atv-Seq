package sequencial;
import java.util.Scanner;
public class Nove {
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("Digite os graus em Fahrenheit: ");
	float grauF;
	grauF = scanner.nextFloat();
	float grauC = (5 * (grauF-32) / 9);
	System.out.println("Temperatura em Celsius: "+grauC + "ºC");
	}
}
