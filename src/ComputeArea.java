import java.util.Scanner;
public class ComputeArea {
    public static void main(String[] args){

    Scanner input = new Scanner(System.in);

    System.out.println("enter your radius");

        double rad = input.nextDouble();
        double area;
        area =rad * rad * Math.PI;
        System.out.println("the area of the circle =" + area );


    }
}
