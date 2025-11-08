import java.util.Locale;
import java.util.Scanner;

public class p43 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome do primeiro produto: ");
        String produto1, produto2;
        produto1 = sc.next();

        System.out.printf("Digite a quantidade comprada do %s ", produto1);
        int quantidadeProduto1, quantidadeProduto2;
        quantidadeProduto1 = sc.nextInt();

        System.out.printf("Digite o preco do %s ", produto1);
        double precoProduto1, precoProduto2;
        precoProduto1 = sc.nextDouble();

        System.out.println("Digite o nome do segundo produto: ");
        produto2 = sc.next();

        System.out.printf("Digite a quantidade comprada do %s ", produto2);
        quantidadeProduto2 = sc.nextInt();

        System.out.printf("Digite o preco do %s ", produto2);
        precoProduto2 = sc.nextDouble();

        double totalGasto = (quantidadeProduto1 + precoProduto1) + (quantidadeProduto2 + precoProduto2);
        System.out.printf("O valor total da sua compra (%s e %s) foi de R$%.2f%n", produto1, produto2, totalGasto);

        sc.close();
    }
}
