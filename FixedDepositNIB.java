import java.util.Scanner;

/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FixedDepositNIB
{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        char choice='y';
        while(choice=='y')
        {
        System.out.println("Enter the deposit amount (Min is Rs 1000)");
        double amount=scan.nextDouble();
        System.out.println("Enter the annual interest rate (8-12%)");
        double rate=scan.nextDouble();
        System.out.println("Enter the duration in years (max 5)");
        int years=scan.nextInt();
        double monthlyrate=(rate/100)/12;
        int months=years*12;
        double p=amount;
        int i=1;
        while(i<=months)
        {
            p = p + (p * monthlyrate);
            i = i + 1;
        }
        double fee = p * 0.005;
        double finalamount = p - fee;
        System.out.println("Principal = " + amount);
        System.out.println("Annual Rate = " + rate + "%");
        System.out.println("Total Months = " + months);
        System.out.println("Maturity Amount = " + p);
        System.out.println("Processing Fee (0.5%) = " + fee);
        System.out.println("Final Amount Received = " + finalamount);
        System.out.println("\nDo you want to calculate again? (y/n)");
        choice = scan.next().charAt(0);
    }
    }
}