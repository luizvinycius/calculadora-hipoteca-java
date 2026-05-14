import java.text.NumberFormat;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("qual é o valor do emprestimo?: ");
        double emprestimo = scanner.nextDouble();

        System.out.print("taxa de juros anual: ");
        double taxa_anual = scanner.nextDouble();
        double taxa_mensal = (taxa_anual / 100) / 12;

        System.out.print("total de parcelas (meses): ");
        int total_parcelas = scanner.nextInt();

        

        double resultado = emprestimo * (taxa_mensal * Math.pow(1 + taxa_mensal, total_parcelas)) / (Math.pow(1 + taxa_mensal, total_parcelas) -1); 
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        System.out.println("Parcela mensal: " + currency.format(resultado));
        scanner.close();
    }
}
