package sequencial;
import java.util.Scanner;

public class Dezesseis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o tamanho da area a ser pintada em metros quadrados: ");
        double area = scanner.nextDouble();
        
        double litros = area / 6.0;
        double latasDouble = litros / 18.0;
        int latas = (int) (latasDouble + 0.99999999999999);
        double precoLatas = latas * 80.0;
        
        double galoesDouble = litros / 3.6;
        int galoes = (int) (galoesDouble + 0.99999999999999);
        double precoGaloes = galoes * 25.0;
        
        System.out.println("Situação 1 - Comprar apenas latas de 18 litros:");
        System.out.println("Quantidade de latas :"+ latas);
        System.out.println("Preco total: R$"+ precoLatas);
        System.out.println("Situação 2 - Comprar apenas galões de 3,6 litros:");
        System.out.println("Quantidade de galoes: "+ galoes);
        System.out.println("Preco total: R$"+ precoGaloes);
        
    }
}