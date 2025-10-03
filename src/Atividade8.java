import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double dper, cgas, consm;

        System.out.print("Distancia Percorrida: ");
        dper = sc.nextDouble();

        System.out.print("Combustível Gasto: ");
        cgas = sc.nextDouble();

        System.out.printf("%n");

        consm = dper / cgas;

        System.out.printf("Consumo Médio = %.2f", consm);

        sc.close();
    }
}
