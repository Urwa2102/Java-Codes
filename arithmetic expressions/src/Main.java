import java.sql.SQLOutput;
import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //double  result= (double)10/3;
        //diff bw pre and post increment
        /*
        int x=35;
        int y=x++; //first copied then incremented, executes x=36, y=35
        int y=++x; //first incremented then copied, executes x=36, y=36
         */
        //wrapper class example below
        /*
        String x="1";
        int new= 2+ Integer.parseInt(x)  ->convert string to int
        Short.parseShort(x)   ->string to short
         */
        System.out.print("Principal: ");
        Scanner input= new Scanner(System.in);
        double principal = input.nextDouble();
        System.out.print("Annual Interest Rate: "); //annual interest rate,period in years, and mortgage calculated
        float rate= input.nextFloat()/12;
        System.out.print("Years: ");
        byte years= input.nextByte();
        double result= principal*(rate*(Math.pow(rate+1,years)))/(Math.pow(rate+1,years)-1);
        String mortgage= NumberFormat.getCurrencyInstance().format(result);
        System.out.print("Mortgage: " + mortgage);


    }
}