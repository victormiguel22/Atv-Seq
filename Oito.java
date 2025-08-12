package sequencial;
import java.util.Scanner;
public class Oito {

	public static void main(String[] args) {
	
	Scanner scanner = new Scanner(System.in);
	double salarioPH;
	int horas;
	
	System.out.println("Quantas horas você trabalhou?: ");
	horas = scanner.nextInt();
	System.out.println("Qual o salário por hora?");
	salarioPH = scanner.nextDouble();
	
	System.out.println("Seu salário é: R$" + horas*salarioPH);
	
	}
}
