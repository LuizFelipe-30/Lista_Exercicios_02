import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        String n1, n2;
        Double i1, i2, med;

        System.out.println("Dados da Primeira Pessoa!");
        System.out.println("Digite o Nome da Primeira Pessoa: ");
        n1 = sc.nextLine();
        System.out.println("Digite a Idade da Primeira Pessoa: ");
        i1 = sc.nextDouble();
        sc.nextLine(); 

        System.out.printf("%n");

        System.out.println("Dados da Segunda Pessoa!");
        System.out.println("Digite o Nome da Segunda Pessoa: ");
        n2 = sc.nextLine(); 
        System.out.println("Digite a Idade da Segunda Pessoa: ");
        i2 = sc.nextDouble();
    
        System.out.printf("%n");

        med = (i1 + i2) / 2; 

        System.out.printf("A idade média de %s e %s é de: %.1f anos", n1, n2, med);

        sc.close();
    }
}
