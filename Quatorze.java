package sequencial;
import java.util.Scanner;

public class Quatorze {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? R$ ");
        double valorHora = scanner.nextDouble();

        System.out.print("Quantas horas trabalhou no mês? ");
        double horasMes = scanner.nextDouble();

        double salarioBruto = valorHora * horasMes;
        double descontoIR = salarioBruto * 0.11;
        double descontoINSS = salarioBruto * 0.08;
        double descontoSindicato = salarioBruto * 0.05;
        double salarioLiquido = salarioBruto - (descontoIR + descontoINSS + descontoSindicato);


        System.out.println("Salário Bruto : R$"+salarioBruto);
        System.out.println("IR (11%) : R$"+descontoIR);
        System.out.println("INSS (8%) : R$"+descontoINSS);
        System.out.println("Sindicato (5%) : R$"+descontoSindicato);
        System.out.println("Salário líquido : R$"+salarioLiquido);
    }
}