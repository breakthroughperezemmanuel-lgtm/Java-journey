import java.util.Scanner;
public class ComputeAverage {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("ENTER YOUR MARKS:");
       double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double d = input.nextDouble();

        double avrg =(a+b+c+d)/4;
        System.out.println("YOUR TOTAL AVERAGE IS  " + avrg );

    }

}
