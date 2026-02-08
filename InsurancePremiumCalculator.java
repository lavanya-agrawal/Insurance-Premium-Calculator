import java.util.Scanner;

public class InsurancePremiumCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine().trim();     // Domestic or Commercial
        double amount = Double.parseDouble(sc.nextLine().trim());
        int claims = Integer.parseInt(sc.nextLine().trim());

        double rate;               // percentage as decimal
        double processing;         // fixed charge
        double bonusRate;          // no-claim bonus %

        if (type.equalsIgnoreCase("Domestic")) {
            processing = 50;
            bonusRate = 0.10;      // 10%
            if (amount < 100000) rate = 0.003;     // 0.3%
            else rate = 0.0025;                   // 0.25%
        } else { // Commercial
            processing = 80;
            bonusRate = 0.15;      // 15%
            if (amount < 250000) rate = 0.005;    // 0.5%
            else rate = 0.0075;                  // 0.75%
        }

        double premium = amount * rate;
        double total = premium + processing;

        double discount = 0;
        if (claims == 0) {
            discount = total * bonusRate;
        }

        double finalPremium = total - discount;

        System.out.printf("%.2f%n", finalPremium);

        sc.close();
    }
}
