import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a Duração em Segundos: ");
        int seg = sc.nextInt();

       int h = seg / 3600;
       int m = (seg % 3600) / 60;
       int s = seg % 60;

        System.out.printf("%d:%d:%d%n", h, m, s);

        sc.close();
    }
}
