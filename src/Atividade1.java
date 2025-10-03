import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double area, preco, lar, com, valmetro;

        System.out.println("Digite o Valor da Largura do Terreno:");
        lar = sc.nextDouble();

        System.out.println("Digite o Valor do Comprimento do Terreno:");
        com = sc.nextDouble();

        System.out.println("Digite o Valor do Metro Quadrado:");
        valmetro = sc.nextDouble();

        area = (lar * com);
        preco = (area * valmetro);

        System.out.printf("Área do Terreno: %.2f%n", area);
        System.out.printf("Preço do Terreno: %.2f%n", preco);


        sc.close();

    }
}
