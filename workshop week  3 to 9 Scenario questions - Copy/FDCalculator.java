import java.util.Scanner;

public class FDCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Fixed Deposit Maturity Calculator ---");

        
        System.out.print("Enter Principal Amount (Rs.): ");
        double principal = input.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double annualRate = input.nextDouble();

        System.out.print("Enter Duration in Years: ");
        int years = input.nextInt();

        
        double monthlyRate = (annualRate / 100) / 12;
        
    
        int totalMonths = years * 12;

        
        double maturityAmount = principal * Math.pow((1 + monthlyRate), totalMonths);

        
        double feeRate = 0.005;
        double processingFee = maturityAmount * feeRate;

        
        double finalAmount = maturityAmount - processingFee;

        
        System.out.println("\n--- FD Statement ---");
        System.out.printf("Total Months:      %d months\n", totalMonths);
        System.out.printf("Monthly Rate:      %.4f (as decimal)\n", monthlyRate);
        System.out.printf("Maturity Amount:   Rs. %.2f\n", maturityAmount);
        System.out.printf("Processing Fee:    Rs. %.2f\n", processingFee);
        System.out.println("-----------------------------------");
        System.out.printf("FINAL PAYOUT:      Rs. %.2f\n", finalAmount);

        input.close();
    }
}