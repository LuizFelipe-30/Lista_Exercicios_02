import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double vraio, area;

        System.out.print("Digite o Valor do Raio do Circulo: ");
        vraio = sc.nextDouble();

        area = Math.PI * Math.pow(vraio, 2);

        System.out.printf("Área = %.2f%n", area);


        sc.close();

    }
}
