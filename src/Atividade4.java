import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double vX, vY, soma;

        System.out.print("Digite o Valor X: ");
        vX = sc.nextDouble();

        System.out.print("Digite o Valor Y: ");
        vY = sc.nextDouble();

        soma = vX + vY;

        System.out.printf("Soma = %.2f", soma);


        sc.close();

    }
}
