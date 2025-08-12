package sequencial;
import java.util.Scanner;

public class Quinze {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o tamanho da area a ser pintada em m²: ");
        double area = scanner.nextDouble();
        double litros = area / 3.0;
        double latasD = litros / 18.0;
        int latas = (int) (latasD + 0.99999999999999);
        double preco = latas * 80.0;
        System.out.println("Quantidade de latas de tinta a serem compradas: "+ latas);
        System.out.println("Preco total: R$" + preco);
    }
}