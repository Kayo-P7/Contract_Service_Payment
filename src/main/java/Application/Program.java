package Application;

import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractServices;
import model.services.PaypalService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Entre os dados do contrato: ");
        System.out.println("Numero: ");
        Integer number = sc.nextInt();
        System.out.println("Data (dd/MM/yyyy): ");
        LocalDate date = LocalDate.parse(sc.next(), dtf);
        System.out.println("Valor do contrato: ");
        double totalValue = sc.nextDouble();

        Contract obj = new Contract(number, date, totalValue);
        System.out.println("Entre com o numero de parcelas: ");
        int n = sc.nextInt();
        ContractServices contractServices = new ContractServices(new PaypalService());
        contractServices.processService(obj, n);

        for (Installment installment : obj.getInstallment()) {
            System.out.println(installment);
        }

        sc.close();
    }
}
