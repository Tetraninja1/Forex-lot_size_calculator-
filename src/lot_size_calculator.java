import java.util.Scanner;

public class lot_size_calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double lotSize=0;
        System.out.println("Enter your currency pair");
        System.out.println("1. EUR/USD");
        System.out.println("2. GBP/USD");
        System.out.println("3. USD/JPY");
        System.out.println("4. XAU/USD");
        System.out.println("5. exit");
        int currencyPair = sc.nextInt();
        if(currencyPair==5){
            System.out.println("Exit");
        }
        System.out.println("Enter your account balance");
        double accountBalance = sc.nextDouble();
        System.out.println("Enter your risk percentage");
        double riskPercentage = sc.nextDouble();
        System.out.println("Enter your stop loss in pips");
        double riskAmount = accountBalance * (riskPercentage / 100);
        double stopLoss = sc.nextDouble();
        if(currencyPair==1){
        lotSize = riskAmount / (stopLoss * 10);
        }else if(currencyPair==2){
            lotSize = riskAmount / (stopLoss * 10);
        }else if(currencyPair==3){
            System.out.print("Enter current USD/JPY price: ");
            double usdjpyPrice = sc.nextDouble();
            double pipValue = 1000 / usdjpyPrice;
            lotSize = riskAmount / (stopLoss * pipValue);
        }else if(currencyPair==4){
            lotSize = riskAmount / (stopLoss * 100);
        }else {
            System.out.println("Invalid currency pair.");
            sc.close();
            return;
        }
        System.out.printf("Lot Size = %.2f%n", lotSize);
    }
}
