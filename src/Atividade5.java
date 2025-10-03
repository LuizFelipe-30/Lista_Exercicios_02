import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double preu, quan, dinr, tro;

        System.out.print("Preço Unitário do Produto: ");
        preu = sc.nextDouble();

        System.out.print("Quantidade Comprada: ");
        quan = sc.nextDouble();

        System.out.print("Dinheiro Recebido: ");
        dinr = sc.nextDouble();

        tro =  dinr - (preu * quan);

        System.out.printf("Troco: %.2f%n", tro);

        sc.close();

    }
}
