import java.util.Scanner;

public class CompoundInterestCalculator {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.println("Enter the principal amount :");
        principal=input.nextDouble();

        System.out.println("Enter the rate (in %) :");
        rate=input.nextDouble()/100;

        System.out.println("Enter the number of times compounded per years :");
        timesCompounded=input.nextInt();

        System.out.println("Enter the number of years :");
        years=input.nextInt();

        amount=principal*Math.pow(1+rate/timesCompounded,timesCompounded*years);

        System.out.println("The amount after"+years+"years is : $ "+amount);

        input.close();

    }
}